import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRCsvDataSource;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {


        String jrxmlPath = "report555555.jrxml";
        String csvPath = "zzzzzzzzzzzzzz.CSV";
        String pdfPath = "saida.pdf";


        JasperReport report = JasperCompileManager.compileReport(jrxmlPath);


        JRCsvDataSource dataSource = new JRCsvDataSource(new File(csvPath));
        dataSource.setUseFirstRowAsHeader(true);
        dataSource.setFieldDelimiter(';');


        Map<String, Object> params = new HashMap<>();
        params.put("P_UG", "201062");             // valor da UG
        //params.put("P_DATA", "15/07/2024");    // valor da data
        params.put("P_ANO_MES", "07-2024");    // valor do ano/mês


        JasperPrint print = JasperFillManager.fillReport(report, params, dataSource);


        JasperExportManager.exportReportToPdfFile(print, pdfPath);

        System.out.println("PDF gerado com sucesso em " + pdfPath);
    }
}
