
=======

# Minecraft NeoForge 1.21.1 — описание мода Meditation Sleep

## Общая идея

Мод добавляет механику **медитации по клавише G**.

Игрок нажимает G → мод принудительно запускает ванильный механизм сна Minecraft → игра считает игрока спящим (как в кровати), но визуально клиент изменяет только рендер позы.

Главная цель:

- использовать настоящую механику сна Minecraft:
  
  - `sleeping = true`
  
  - прохождение ночи
  
  - события сна
  
  - выход из сна
  
  - ванильные проверки

но при этом:

- не использовать кровать;

- не ломать обычный сон;

- визуально отличать медитацию от сна в кровати.

---

# Главная проблема, которую решает мод

Minecraft связывает:

```
isSleeping()
        |
        v
Pose.SLEEPING
        |
        v
LivingEntityRenderer
        |
        v
лежачая модель игрока
```

Если просто вызвать:

```java
player.startSleepInBed(pos);
```

то Minecraft автоматически делает:

```java
pose = SLEEPING
```

Из-за этого игрок выглядит как лежащий в кровати.

Попытки менять:

```java
setForcedPose(Pose.STANDING)
```

или:

```java
setPose(Pose.STANDING)
```

не работают стабильно, потому что сервер и клиент синхронизируют состояние сна.

Поэтому решение сделано только на уровне клиентского рендера.

---

# Архитектура

## 1. Сервер запускает настоящий сон

Главный класс:

```
sleep/MeditationHandler.java
```

Метод:

```java
meditate(ServerPlayer player)
```

Работает так:

1. Проверяет, спит ли игрок.

Если да:

```java
player.stopSleepInBed(false, true);
```

останавливает медитацию.

---

Если нет:

Берётся позиция игрока:

```java
BlockPos pos = player.blockPosition();
```

И запускается ванильный сон:

```java
player.startSleepInBed(pos);
```

Minecraft считает, что игрок спит.

---

После успешного запуска:

```java
MeditationData.start(player.getUUID());
```

Игрок записывается как медитирующий.

---

# 2. SleepEvents

Файл:

```
sleep/SleepEvents.java
```

Содержит:

```java
CanContinueSleepingEvent
```

В событии:

```java
event.setContinueSleeping(true);
```

Это позволяет игроку продолжать спать без настоящей кровати.

Обычная ванильная логика Minecraft требует кровать.

Медитация эту проверку отключает.

---

# 3. Клавиша G

Файл:

```
WicherMeditationModClient.java
```

Регистрирует:

```java
GLFW_KEY_G
```

После нажатия G клиент запускает анимацию и через 40 тиков отправляет
`MeditationRequestPayload`. Сервер получает игрока из контекста пакета
и вызывает `MeditationHandler.meditate(serverPlayer)`. Клиент узнаёт
результат через `MeditationStatePayload`.

При входе в медитацию обработчик `PlayerSetSpawnEvent` блокирует установку
точки возрождения на месте игрока. При обычном сне кровать по-прежнему
устанавливает точку возрождения.

---

# 4. MeditationClientState

Файл:

```
client/MeditationClientState.java
```

Это простой клиентский флаг:

```java
private static boolean meditationSleep;
```

Он означает:

```
true
=
сейчас активна медитация через G
```

Используется только клиентом.

Методы:

```java
start()
```

Включает режим медитации.

---

```java
stop()
```

Выключает режим.

---

```java
isMeditating()
```

Проверяет состояние.

---

# 5. Отслеживание выхода из сна

Файл:

```
client/MeditationClientTick.java
```

Каждый клиентский тик:

проверяется:

```java
mc.player.isSleeping()
```

Состояния:

## Начало сна

Было:

```
sleeping=false
```

Стало:

```
sleeping=true
```

Логируется:

```
Client detected sleep start
```

---

## Выход из сна

Было:

```
sleeping=true
```

Стало:

```
sleeping=false
```

Тогда:

```java
MeditationClientState.stop();
```

выключает режим медитации.

Это работает для:

- выхода через Shift;

- окончания сна;

- любых других способов пробуждения.

---

# 6. Главный фикс визуальной позы

Файл:

```
mixin/LivingEntityRendererMixin.java
```

Это ключевой элемент.

Миксин НЕ меняет:

- серверную позу;

- состояние сна;

- игрока;

- сущность.

Он вмешивается только в момент рендера.

---

Minecraft при рендере вызывает:

```java
entity.hasPose(Pose.SLEEPING)
```

Миксин перехватывает этот вызов:

```java
@Redirect(
method="setupRotations"
)
```

---

Проверка:

```java
if(
pose == Pose.SLEEPING
&& entity == Minecraft.getInstance().player
&& MeditationClientState.isMeditating()
)
```

То есть:

Меняем только:

- текущего локального игрока;

- только во время медитации;

- только проверку сна.

---

Когда условие выполняется:

```java
return false;
```

Minecraft думает:

```
игрок не имеет Pose.SLEEPING
```

и рендерит его стоящим.

---

При этом:

сервер продолжает считать:

```
player.isSleeping() = true
```

Поэтому:

- ночь пропускается;

- сон работает;

- события работают;

- игрок остаётся в состоянии сна.

---

# Почему обычная кровать работает

Очень важно:

Миксин проверяет:

```java
MeditationClientState.isMeditating()
```

Если:

```
false
```

то работает оригинальный Minecraft:

```java
return entity.hasPose(pose);
```

То есть:

Обычный сон:

```
sleeping=true
pose=SLEEPING
render=SLEEPING
```

Медитация:

```
sleeping=true
pose=SLEEPING
render=STANDING
```

---

# Текущая схема состояний

## Обычный сон

```
Игрок ложится в кровать

        |
        v

Minecraft:
sleeping=true

        |
        v

Meditation flag=false

        |
        v

Renderer:
hasPose(SLEEPING)=true

        |
        v

Игрок лежит
```

---

## Медитация G

```
Нажатие G

        |
        v

ServerPlayer.startSleepInBed()

        |
        v

sleeping=true

        |
        v

MeditationClientState=true

        |
        v

RendererMixin ловит Pose.SLEEPING

        |
        v

возвращает false

        |
        v

Игрок стоит визуально
```

---

# Важные ограничения текущей реализации

## Мультиплеер

Запрос медитации передаётся на сервер отдельным payload-пакетом:

```
Client -> Packet -> Server -> MeditationHandler -> Client
```

Сервер разрешает первоначальный вход в сон только для этого запроса. Поэтому
обычный сон в кровати сохраняет ванильные проверки. Если медитирующий игрок и
другие игроки удовлетворяют `playersSleepingPercentage`, серверная механика сна
проматывает время и пробуждает всех спящих игроков.

---

## MeditationData используется только сервером

Есть:

```java
Set<UUID> MEDITATING
```

Визуальный эффект по-прежнему работает через:

```java
MeditationClientState
```

`MeditationData` хранит серверное состояние, разрешение разового входа в сон и
очищается после завершения сна.

---

# Не менять без необходимости

Следующие вещи были проверены и сломали механику:

❌ `stopSleeping()`

ломает сам сон.

---

❌ `setForcedPose(Pose.STANDING)`

ломает синхронизацию клиента.

---

❌ `RemotePlayerMixin`

не нужен.

Проблема была не в RemotePlayer, а в рендере.

---

❌ `EntityMixin.hasPose()`

ломает кровати и всех сущностей.

---

# Итоговая философия решения

Мод НЕ пытается заставить Minecraft думать:

```
игрок не спит
```

Он делает:

```
игрок спит по механике

но клиентский renderer считает его не лежащим
```

То есть разделение:

```
SERVER:
сон настоящий

CLIENT:
визуально другая поза
```

Именно это позволяет одновременно иметь:

✅ пропуск ночи  
✅ ванильный сон  
✅ выход из сна  
✅ события сна  
✅ нормальную кровать  
✅ отдельную позу медитации

---

Это описание соответствует текущей рабочей версии. Для дальнейших изменений надо отталкиваться именно от этой архитектуры.
