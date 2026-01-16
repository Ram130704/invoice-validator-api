package com.example.invoice_validator.model;


import jakarta.persistence.*;
import java.util.Date;


@Entity
public class Invoice 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String vendor;
    private Double amount;

    private Date invoiceDate;

    private String status = "PENDING";


    public Invoice() {

    }


    public Invoice(String vendor, Double amount, Date invoiceDate){
    this.vendor = vendor;
    this.amount = amount;
    this.invoiceDate = invoiceDate;
    this.status = "PENDING";
}

    public Long getId(){
        return id;
    }

    public String getVendor() {
        return vendor;
    }
    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public Double getAmount(){
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getInvoiceDate() {
        return invoiceDate;
    }
    public void setInvoiveDate(Date invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

}
