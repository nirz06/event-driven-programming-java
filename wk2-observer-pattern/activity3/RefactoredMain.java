public class RefactoredMain {
    public static void main(String[] args) {
        DataModel model = new DataModel();

        LabelDisplay label = new LabelDisplay();
        BarChartDisplay bar = new BarChartDisplay();
        TextLogger logger = new TextLogger();

        model.addObserver(label);
        model.addObserver(bar);
        model.addObserver(logger);

        model.setValue(5);
        System.out.println();
        model.setValue(12);

        System.out.println("\n--- Removing BarChart ---");
        model.removeObserver(bar);
        model.setValue(3);
    }
}