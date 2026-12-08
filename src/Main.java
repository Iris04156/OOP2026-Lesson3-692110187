// Task 6
public class Main {
    public static void main(String[] args) {
        // TODO Task 6:
        //  1. Create 3 products:
        Product notebook = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product pen = new Product("P002", "Pen", 15.0);
        Product bag = new Product("P003", "Bag", 250.0, 3, "Bags");


        //  2. Print these 6 lines. Use the CLASS NAME for static members,
        //     for example Product.getTotalProducts() and PriceUtil.toBaht(...)
        //       Products created: 3
        System.out.println("Products created: " + Product.getTotalProducts());
        //       P003 id: 3
        System.out.println("P003 id: " + bag.id);
        //       Pen with VAT: 16.05 THB
        System.out.println("Pen with VAT: " + PriceUtil.toBaht(PriceUtil.withVat(pen.price)));
        //       Bag low stock: true
        System.out.println("Bag low stock: " + bag.isLowStock());
        //       Bag 20% off: 200.00 THB
        System.out.println("Bag 20% off: " + PriceUtil.toBaht(PriceUtil.applyDiscount(bag.price, 20)));
        //       Cheaper: Pen
        System.out.println("Cheaper: " + Product.cheaper(notebook, pen).name);
    }
}
