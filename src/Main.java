import com.ecom.invoice.*;
import com.ecom.order.Order;
import com.ecom.product.Pen;
import com.ecom.product.Product;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Product pen = new Pen(1);
        Order order = new Order(pen);
        order.createOrder(pen);

        Invoice invoice = new Invoice(order);
        InvoiceDoa invoiceDoa = new InvoiceDoa();
        invoiceDoa.saveInvoiceToDb(invoice);

        InvoiceViewer pdfInvoiceViewerViewer = new PdfInvoiceViewerViewer();
        pdfInvoiceViewerViewer.printInvoice(invoice);

        InvoiceViewer csvInvoiceViewerViewer = new CsvInvoiceViewer();
        csvInvoiceViewerViewer.printInvoice(invoice);

    }
}