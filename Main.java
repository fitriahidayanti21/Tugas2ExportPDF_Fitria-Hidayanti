import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main extends JFrame {

    private JLabel fileLabel;
    private JTextArea hasilArea;
    private File selectedFile;

    public Main() {

        setTitle("Template Method - Export Data");
        setSize(500,350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        fileLabel = new JLabel("Belum ada file dipilih");
        hasilArea = new JTextArea();
        hasilArea.setEditable(false);

        JButton pilihFile = new JButton("Pilih File");
        JButton pdfBtn = new JButton("Export PDF");
        JButton excelBtn = new JButton("Export Excel");
        JButton csvBtn = new JButton("Export CSV");

        pilihFile.addActionListener(e -> pilihFile());

        pdfBtn.addActionListener(e -> exportFile(new PDFExporter()));

        excelBtn.addActionListener(e -> exportFile(new ExcelExporter()));

        csvBtn.addActionListener(e -> exportFile(new CSVExporter()));

        JPanel atas = new JPanel();
        atas.add(pilihFile);

        JPanel tombol = new JPanel();
        tombol.add(pdfBtn);
        tombol.add(excelBtn);
        tombol.add(csvBtn);

        add(atas, BorderLayout.NORTH);
        add(fileLabel, BorderLayout.CENTER);
        add(tombol, BorderLayout.SOUTH);
        add(new JScrollPane(hasilArea), BorderLayout.EAST);

        setVisible(true);
    }

    private void pilihFile() {

        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if(result == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
            fileLabel.setText("File : " + selectedFile.getName());
        }
    }

    private void exportFile(DataExporter exporter) {

        if(selectedFile == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih file terlebih dahulu!"
            );

            return;
        }

        String hasil = exporter.exportData(
                selectedFile.getName()
        );

        hasilArea.setText(
                "File Asli : " + selectedFile.getName()
                + "\n\nBerhasil Export Menjadi:\n"
                + hasil
        );
    }

    public static void main(String[] args) {
        new Main();
    }
}