# Seminar 5 — GoF (Factory Method + Builder)

## Что сделано по требованиям

1) **Factory Method для спутников**
- `SatelliteFactory` — абстрактная фабрика
- `CommunicationSatelliteFactory`, `ImagingSatelliteFactory` — конкретные фабрики
- Создание спутников вынесено из сервисного кода (см. `SpaceOperationCenterService`)
- Тесты фабрик: `FactoryAndBuilderTest`

2) **Builder для EnergySystem**
- `EnergySystem` больше не создаётся через публичный конструктор
- `EnergySystem.builder()` -> fluent builder
- Валидация/дефолты/нормализация внутри билдера

3) Опционально (если захочешь расширить)
- Аналогичный builder можно сделать для `SatelliteConstellation` (пакет `domain`)
- Либо фабрику для группировок (если появятся разные типы группировок)

## Как запустить

```bash
./gradlew test
./gradlew bootRun
```


