public class StatisticsDisplay implements Observer {
    private float maxTemperature = Float.MIN_VALUE;
    private float minTemperature = Float.MAX_VALUE;
    private float temperatureSum;
    private int measurementCount;

    @Override
    public void update(float temperature, float humidity, float pressure) {
        temperatureSum += temperature;
        measurementCount++;
        maxTemperature = Math.max(maxTemperature, temperature);
        minTemperature = Math.min(minTemperature, temperature);

        float averageTemperature = temperatureSum / measurementCount;
        System.out.println("  [Statistics] Avg: " + averageTemperature
                + "°C, Max: " + maxTemperature
                + "°C, Min: " + minTemperature + "°C");
    }
}
