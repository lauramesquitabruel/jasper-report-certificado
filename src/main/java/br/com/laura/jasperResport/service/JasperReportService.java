package br.com.laura.jasperResport.service;

import br.com.laura.jasperResport.model.Aluno;
import net.sf.jasperreports.engine.*;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

@Service
public class JasperReportService {
    public static final String CERTIFICADOS = "classpath:jasper/certificados/";
    public static final String IMAGE = "classpath:jasper/img/certificado-img-jasper.jpg";

    public static final String ARQUIVOJRXML = "certificado.jrxml";
    public static final Logger LOGGER = LoggerFactory.getLogger(JasperReportService.class);
    public static final String DESTINOPDF = "C:\\jasper-report\\";

    public void gerar(Aluno aluno)  throws IOException {
        byte[] img = this.loadImage(IMAGE);

        Map<String, Object> params = new HashMap<>();
        params.put("nome", aluno.getNome());
        params.put("curso", aluno.getCurso());
        params.put("cargaHoraria", aluno.getCargaHoraria());
        params.put("dataInicioCurso", aluno.getDataInicioCurso());
        params.put("dataTerminoCurso", aluno.getDataTerminoCurso());
        params.put("imageJasper", img);

        String pathAbsolute = getAbsolutePath();

        try{
            //param = nome do arquivo
            String folder = getFolderSave("certificados-salvos");
            //compilação
            JasperReport report = JasperCompileManager.compileReport(pathAbsolute);
            LOGGER.info("report compilado: {} ", pathAbsolute);
            //impressão
            JasperPrint print = JasperFillManager.fillReport(report, params, new JREmptyDataSource());
            LOGGER.info("jasper print");
            //exportação
            JasperExportManager.exportReportToPdfFile(print, folder);
            LOGGER.info("PDF EXPORTADO PARA: {}", folder);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void createFolder(String name){
        File folder = new File(name);
        if(!folder.exists()){
            folder.mkdir();
        }

    }

    private String getFolderSave(String name){
        this.createFolder(DESTINOPDF);
        return DESTINOPDF+name.concat(".pdf");

    }

    private String getAbsolutePath() throws FileNotFoundException {
        return ResourceUtils.getFile(CERTIFICADOS + ARQUIVOJRXML).getAbsolutePath();
    }

    private byte[] loadImage(String image) throws IOException {
        String img = ResourceUtils.getFile(image).getAbsolutePath();
        File file = new File(img);
        try(InputStream inputStream = new FileInputStream(file)){
            return IOUtils.toByteArray(inputStream);
        }
    }
}
