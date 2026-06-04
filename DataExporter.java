public abstract class DataExporter {

    public final String exportData(String fileName) {

        readData(fileName);
        processData(fileName);

        return export(fileName);
    }

    protected void readData(String fileName) {
        System.out.println("Membaca file: " + fileName);
    }

    protected void processData(String fileName) {
        System.out.println("Memproses file: " + fileName);
    }

    protected abstract String export(String fileName);
}