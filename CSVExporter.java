public class CSVExporter extends DataExporter {

    @Override
    protected String export(String fileName) {
        return fileName.replace(".txt", ".csv");
    }
}