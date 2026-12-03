package model;

import java.time.LocalDateTime;

public class Receipt {
     private String receiptNumber;
     private Sale sale;
     private LocalDateTime issuedAt;

     public Receipt(String receiptNumber, Sale sale) {
          this.receiptNumber = receiptNumber;
          this.sale = sale;
          this.issuedAt = LocalDateTime.now();
     }

     public String getReceiptNumber() {
          return receiptNumber;
     }

     public Sale getSale() {
          return sale;
     }

     public LocalDateTime getIssuedAt() {
          return issuedAt;
     }

     public double getTotal() {
          return sale.getTotal();
     }
}
