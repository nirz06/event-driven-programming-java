public class BarChartDisplay implements DataObserver {
    @Override
    public void onDataChanged(int newValue) {
        System.out.println("BarChart: " + "█".repeat(Math.max(0, newValue)));
    }
}