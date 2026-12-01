package service;

public class SalesService {

 
    private final ProductService productService;
    private final CustomerService customerService;
    private final StockService stockService;

 
    public SalesService(
            ProductService productService,
            CustomerService customerService,
            StockService stockService) {

        this.productService = productService;
        this.customerService = customerService;
        this.stockService = stockService;
    }
}
