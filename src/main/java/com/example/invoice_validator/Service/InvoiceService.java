package com.example.invoice_validator.Service;

import org.springframework.stereotype.Service;
import com.example.invoice_validator.Repository.InvoiceRepository;
import com.example.invoice_validator.model.Invoice;

import java.util.Date;
import java.util.List;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public Invoice validateAndSaveInvoice(Invoice invoice) {
        // Rule A: negative check
        if (invoice.getAmount() < 0) {
            throw new IllegalArgumentException("Invoice amount cannot be negative");
        }

        // Rule B: date check
        if (invoice.getInvoiceDate().after(new Date())) {
            throw new IllegalArgumentException("Invoice date cannot be in the future");
        }

        // Rule C: risk check
        if (invoice.getAmount() > 10000) {
            invoice.setStatus("MANUAL_REVIEW");
        } 
        // Rule D: Approval
        else {
            invoice.setStatus("APPROVED");
        }

        return invoiceRepository.save(invoice);
    }
     public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public List<Invoice> getInvoicesByStatus(String status) {
        return invoiceRepository.findByStatus(status);
    }
    
}
