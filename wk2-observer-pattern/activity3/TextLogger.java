public class TextLogger implements DataObserver {
    @Override
    public void onDataChanged(int newValue) {
        System.out.println("[LOG] Data changed to: " + newValue);
    }
}