import com.quantumheal.config.Config;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.LocalDateTime;

// src/main/java/com/quantumheal/reporter/EmailReportSender.java
@Component
public class EmailReportSender {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private Config config;

    @Value("${email.enabled}")
    private boolean emailEnabled;

    public void sendReport() throws MessagingException {
        if (!emailEnabled) return;

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(config.emailTo().split(","));
        helper.setSubject("Test Execution Report - " + LocalDateTime.now());
        helper.setText("Please find attached the latest execution report.");

        File pdf = new File("extent-reports/ExtentPdf.pdf");
        helper.addAttachment("TestReport.pdf", pdf);

        mailSender.send(message);
    }
}