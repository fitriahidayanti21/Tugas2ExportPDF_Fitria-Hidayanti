public class ExcelExporter extends DataExporter {

    @Override
    protected String export(String fileName) {
        return fileName.replace(".txt", ".xlsx");
    }
}