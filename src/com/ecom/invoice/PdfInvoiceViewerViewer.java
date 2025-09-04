package com.ecom.invoice;

public class PdfInvoiceViewerViewer implements InvoiceViewer {
    @Override
    public void printInvoice(Invoice invoice) {
        System.out.println("Generated invoice in PDF format..");
    }
}
