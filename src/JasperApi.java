                import static spark.Spark.*;
                import net.sf.jasperreports.engine.*;
                import net.sf.jasperreports.engine.data.JRCsvDataSource;

                import java.io.*;
                import java.util.HashMap;
                import java.util.Map;
                import java.awt.Desktop;

                public class JasperApi {

                    public static void main(String[] args) {

                        System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "error");

                        port(4567);

                        post("/relatorio", (req, res) -> {


                            String pUg = req.queryParams("P_UG");
                            String pData = req.queryParams("P_DATA");
                            String pAnoMes = req.queryParams("P_ANO_MES");


                            String jrxmlPath = "report555555.jrxml";
                            String csvPath = "zzzzzzzzzzzzzz.CSV";
                            String pdfPath = "RelatórioFinal.pdf";


                            JasperReport report = JasperCompileManager.compileReport(jrxmlPath);


                            JRCsvDataSource dataSource = new JRCsvDataSource(new File(csvPath));
                            dataSource.setUseFirstRowAsHeader(true);
                            dataSource.setFieldDelimiter(';');


                            Map<String, Object> params = new HashMap<>();
                            params.put("P_UG", pUg);
                            params.put("P_DATA", pData);
                            params.put("P_ANO_MES", pAnoMes);


                            JasperPrint print = JasperFillManager.fillReport(report, params, dataSource);



                            ByteArrayOutputStream baos = new ByteArrayOutputStream();
                            JasperExportManager.exportReportToPdfStream(print, baos);
                            JasperExportManager.exportReportToPdfFile(print, pdfPath);
                            System.out.println("Servidor incializado com sucesso !");


                            try {
                                if (Desktop.isDesktopSupported()) {
                                    Desktop.getDesktop().open(new File(pdfPath));
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                            }



                            res.type("application/pdf");
                            res.header("Content-Disposition", "inline; filename=relatorio.pdf");

                            return baos.toByteArray();

                        });
                    }
                }
