
package org.example;

public class Main {

    public static void main(String[] args) {

        java.util.List<GenericRepository<Product, Integer>> repositories =
                java.util.List.of(
                        new MapProductRepository(),
                        new SetProductRepository(),
                        new SortedListProductRepository()
                );

        String[] names = {
                "HashMap Repository",
                "HashSet Repository",
                "Sorted ArrayList Repository"
        };

        System.out.println("E-Commerce Product Catalogue");
        System.out.println("============================");

        for (int r = 0; r < repositories.size(); r++) {

            GenericRepository<Product, Integer> repository =
                    repositories.get(r);

            long startTime = System.nanoTime();

            for (int i = 1; i <= 10000; i++) {

                Product product;

                if (i % 2 == 0) {
                    product = new PhysicalProduct(
                            i, "Physical Product " + i,
                            100.0 + i, "Electronics", 50.0
                    );
                } else {
                    product = new DigitalProduct(
                            i, "Digital Product " + i,
                            100.0 + i, "Software", 10.0
                    );
                }

                repository.save(product);
            }

            long endTime = System.nanoTime();

            System.out.println("\n" + names[r]);
            System.out.println("Total records: " + repository.count());
            System.out.println("First product ID: "
                    + repository.findAll().get(0).getId());
            System.out.println("Execution time: "
                    + (endTime - startTime) / 1_000_000.0 + " ms");
        }
    }
}
