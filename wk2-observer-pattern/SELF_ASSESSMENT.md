# Week 2 Observer Pattern - Self Assessment

## Demonstrations

- [ ] Activity 1 defines `Subject` and `Observer` interfaces for the weather station.
- [ ] `WeatherData` registers, removes, and notifies observers.
- [ ] Current conditions, statistics, and forecast displays receive weather updates.
- [ ] Removing an observer prevents it from receiving later updates.
- [ ] Activity 2 demonstrates the deprecated `java.util.Observable` pull mechanism.
- [ ] Activity 3 shows the difference between tightly coupled and observer-based designs.
- [ ] `DataModel` allows displays to register and unregister independently.
- [ ] Activity 4 demonstrates `PropertyChangeListener` and `PropertyChangeSupport`.
- [ ] The notification mechanism comparison identifies the recommended approach for each use case.

## Reflection

1. The Observer Pattern separates a subject from objects that need to respond to its state changes. A subject maintains a collection of observers and notifies them when relevant state changes.
2. Push notification sends changed data in the `update` or event arguments. Pull notification sends no details and requires observers to query the subject for current values.
3. The weather station uses push notification because `update(temperature, humidity, pressure)` receives the changed measurements directly.
4. The legacy `java.util.Observer` API uses pull notification. It requires `Observable` inheritance, is deprecated in modern Java, and makes pull data retrieval part of the notification flow.
5. Loosely coupled code lets the subject notify an interface or listener abstraction instead of directly calling concrete display classes. This makes it possible to add or remove observers without changing the subject.
6. `PropertyChangeSupport` reduces listener boilerplate and fires `PropertyChangeEvent` objects containing the property name, old value, and new value.

## Testing

- [ ] Run `WeatherStationMain` and confirm all three displays show the first three measurements.
- [ ] Confirm `ForecastDisplay` stops receiving updates after it is removed.
- [ ] Run `LegacyMain` and confirm the legacy display pulls temperature and humidity from `LegacyWeatherData`.
- [ ] Run `TightlyCoupledSystem` and confirm it directly updates both display classes.
- [ ] Run `RefactoredMain` and confirm values reach the label, bar chart, and text logger.
- [ ] Confirm removing `BarChartDisplay` prevents it from receiving the final value.
- [ ] Run `PropertyChangeDemo` and confirm both listeners receive Alice and Bob name changes.
- [ ] Review `Comparison.md` and identify custom Observer, PropertyChangeListener, and JavaFX Bindings as appropriate mechanisms for their respective modern use cases.
