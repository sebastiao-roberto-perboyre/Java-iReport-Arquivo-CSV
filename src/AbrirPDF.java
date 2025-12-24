import java.awt.Desktop;
import java.io.File;

public class AbrirPDF {
    public static void main(String[] args) {
        try {
            File pdfFile = new File("C:\\NovoProjetoparaCSV\\CastigoDosInferno\\RelatórioFinal.pdf");

            if (pdfFile.exists()) {
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(pdfFile);
                } else {
                    System.out.println("Desktop não é suportado neste sistema.");
                }
            } else {
                System.out.println("Arquivo não encontrado!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
