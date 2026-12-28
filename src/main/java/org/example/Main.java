
package org.example;

public class Main {

    public static void main(String[] args) {

        ProductCatalogue catalogue = new ProductCatalogue();

        long startTime = System.nanoTime();

        for (int i = 1; i <= 5000; i++) {
            Product product = new Product(
                    i,
                    "Product " + i,
                    100.0 + i,
                    "Electronics"
            );

            catalogue.addProduct(product);
        }

        long endTime = System.nanoTime();

        System.out.println("E-Commerce Product Catalogue");
        System.out.println("-----------------------------");
        System.out.println("Total products: " + catalogue.getProductCount());
        System.out.println("First product: " + catalogue.getAllProducts().get(0).getName());
        System.out.println("Last product: " + catalogue.getAllProducts().get(4999).getName());
        System.out.println("Execution time: " + (endTime - startTime) / 1_000_000.0 + " ms");
    }
}
