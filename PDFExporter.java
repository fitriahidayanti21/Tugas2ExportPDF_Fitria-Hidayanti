public class PDFExporter extends DataExporter {

    @Override
    protected String export(String fileName) {
        return fileName.replace(".txt", ".pdf");
    }
}