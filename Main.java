
import java.util.*;

class IdNotFound extends Exception {
    public IdNotFound(String message) {
        super(message);
    }
}

class ProductNotFound extends Exception {
    public ProductNotFound(String message) {
        super(message);
    }
}

class Employee {
    private HashMap<Integer, String> eMap = new HashMap<>();

    public void addEmployee(int id, String name) {
        eMap.put(id, name);
    }

    public String getEmployee(int id) throws IdNotFound {
        if (!eMap.containsKey(id)) {
            throw new IdNotFound("Error: Employee ID not found!");
        }
        return eMap.get(id);
    }

    public void displayEmployees() {
        if(eMap.isEmpty()) {
            System.out.println("No employees added yet.");
            return;
        }
        for (Map.Entry<Integer, String> entry : eMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }
    }
}

class Product {
    private HashMap<String, Double> pMap = new HashMap<>();

    public void addProduct(String id, double price) {
        pMap.put(id, price);
    }

    public void applyDiscount(String productId, double discountPercent)
            throws ProductNotFound, IllegalArgumentException {
                if (!pMap.containsKey(productId)) {
                    throw new ProductNotFound("Error: Product ID not found!");
                }
                if (discountPercent < 0 || discountPercent > 100) {
                    throw new IllegalArgumentException("Error: Discount percentage must be between 0 and 100!");
                }
                double newPrice = pMap.get(productId) * (1 - discountPercent / 100.0);
                pMap.put(productId, newPrice);
                System.out.println("New price for " + productId + ": $" + newPrice);
    }

    public void displayProducts() {
        if(pMap.isEmpty()) {
            System.out.println("No products added yet.");
            return;
        }
        for (Map.Entry<String, Double> entry : pMap.entrySet()) {
            System.out.println(entry.getKey() + " = $" + entry.getValue());
        }
    }
}
 public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee emp = new Employee();
        Product prd = new Product();
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Retrieve Employee by ID");
            System.out.println("3. Display All Employees");
            System.out.println("4. Add Product");
            System.out.println("5. Apply Discount to Product");
            System.out.println("6. Display All Products");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID and Name: ");
                    int empId = sc.nextInt();
                    sc.nextLine();
                    String empName = sc.nextLine();
                    emp.addEmployee(empId, empName);
                    break;
                    case 2:
                        System.out.print("Enter Employee ID to retrieve: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        try {
                            String name = emp.getEmployee(id);
                            System.out.println("Name: " + name);
                        } catch (IdNotFound e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 3:
                        System.out.println("All Employees:");
                        emp.displayEmployees();
                        break;

                    case 4:
                        System.out.print("Enter Product ID: ");
                        String prodId = sc.nextLine();
                        System.out.print("Enter Product Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        prd.addProduct(prodId, price);
                        System.out.println("Product added!");
                        break;

                    case 5:
                         System.out.print("Enter Product ID: ");
                         String pid = sc.nextLine();
                         System.out.print("Enter Discount Percentage: ");
                         double discount = sc.nextDouble();
                         sc.nextLine();
                         try {
                             prd.applyDiscount(pid, discount);
                         } catch (ProductNotFound | IllegalArgumentException e) {
                             System.out.println(e.getMessage());
                         }
                         break;

                    case 6:
                        System.out.println("All Products:");
                        prd.displayProducts();
                        break;

                    case 7:
                        System.out.println("Exiting program...");
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
