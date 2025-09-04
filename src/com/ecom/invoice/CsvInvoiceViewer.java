package com.ecom.invoice;

public class CsvInvoiceViewer implements InvoiceViewer {
    @Override
    public void printInvoice(Invoice invoice) {
        System.out.println("Generated invoice in CSV format..");
    }
}
