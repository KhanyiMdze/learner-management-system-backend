package com.lms.learner_management_system.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import com.lms.learner_management_system.dto.AdmissionEnquiryRequest;
import com.lms.learner_management_system.entity.School;
import com.lms.learner_management_system.exception.ResourceNotFoundException;
import com.lms.learner_management_system.repository.SchoolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class AdmissionPdfService {

    private final SchoolRepository schoolRepository;

    public byte[] generateEnquiryPdf(AdmissionEnquiryRequest request) {
        School school = schoolRepository.findById(request.getSchoolId())
                .orElseThrow(() -> new ResourceNotFoundException("School not found: " + request.getSchoolId()));

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4, 36, 36, 36, 36);
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font bold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
            Font normal = FontFactory.getFont(FontFactory.HELVETICA, 11);
            Font notice = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, java.awt.Color.RED);

            Paragraph header = new Paragraph(school.getName(), titleFont);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);

            if (school.getCircuit() != null) {
                Paragraph circuit = new Paragraph("Circuit: " + school.getCircuit(), normal);
                circuit.setAlignment(Element.ALIGN_CENTER);
                document.add(circuit);
            }

            if (school.getAddress() != null) {
                Paragraph addr = new Paragraph(school.getAddress(), normal);
                addr.setAlignment(Element.ALIGN_CENTER);
                document.add(addr);
            }

            document.add(new Paragraph(" "));

            Paragraph docTitle = new Paragraph("ADMISSION ENQUIRY FORM", bold);
            docTitle.setAlignment(Element.ALIGN_CENTER);
            document.add(docTitle);

            Paragraph disclaimer = new Paragraph(
                    "IMPORTANT: This is an enquiry document only. It is NOT an online admission or acceptance confirmation. " +
                            "Please print and submit this form physically to the school.",
                    notice
            );
            disclaimer.setAlignment(Element.ALIGN_CENTER);
            document.add(disclaimer);

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Date generated: " +
                    LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy")), normal));
            document.add(new Paragraph(" "));

            addField(document, "Learner Full Name", request.getLearnerFullName(), bold, normal);
            addField(document, "Parent / Guardian Name", request.getGuardianName(), bold, normal);
            addField(document, "Contact Number", request.getContactNumber(), bold, normal);
            if (request.getEmail() != null && !request.getEmail().isBlank()) {
                addField(document, "Email", request.getEmail(), bold, normal);
            }
            addField(document, "Grade Applying For", request.getGradeApplyingFor(), bold, normal);
            if (request.getPreviousSchool() != null && !request.getPreviousSchool().isBlank()) {
                addField(document, "Previous School", request.getPreviousSchool(), bold, normal);
            }
            if (request.getNotes() != null && !request.getNotes().isBlank()) {
                addField(document, "Additional Notes", request.getNotes(), bold, normal);
            }

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Parent / Guardian Signature: ______________________________", normal));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("For school office use only:", bold));
            document.add(new Paragraph("Received by: ____________________     Date: ______________", normal));

            document.close();
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate admission enquiry PDF", e);
        }
    }

    private void addField(Document doc, String label, String value, Font bold, Font normal) throws DocumentException {
        Paragraph p = new Paragraph();
        p.add(new Chunk(label + ": ", bold));
        p.add(new Chunk(value != null ? value : "", normal));
        doc.add(p);
    }
}