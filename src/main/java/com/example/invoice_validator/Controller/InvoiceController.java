package com.example.invoice_validator.Controller;


import com.example.invoice_validator.model.Invoice;
import com.example.invoice_validator.Service.InvoiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {
    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PostMapping
    public ResponseEntity<?> createInvoice(@RequestBody Invoice invoice) {
        try {
            return ResponseEntity.ok(invoiceService.validateAndSaveInvoice(invoice));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

     @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    // GET /api/invoices/filter?status=APPROVED
    @GetMapping("/filter")
    public List<Invoice> filterInvoices(@RequestParam String status) {
        return invoiceService.getInvoicesByStatus(status);
    }
    
}
