import java.io.*;
import java.util.*;
import java.util.regex.*;
// --------------------------------------------------------
// MODULE 4 & 5: OOP, Inheritance, Abstraction, Interfaces
// --------------------------------------------------------

// Interface (MODULE 5: Interfaces & polymorphism)
interface Discountable {
    double applyDiscount(double totalCost, int percent);
}

// Abstract base class (MODULE 5: Abstraction)
abstract class GroceryItem implements Serializable, Discountable {
    private String name;
    private int quantity;

    // Static data (MODULE 4: static)
    private static int totalItemsCreated = 0;

    public GroceryItem(String name, int quantity) throws InvalidQuantityException {
        if (quantity <= 0) throw new InvalidQuantityException("Quantity must be positive.");
        this.name = name;
        this.quantity = quantity;
        totalItemsCreated++;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) throws InvalidQuantityException {
        if (quantity <= 0) throw new InvalidQuantityException("Quantity must be positive.");
        this.quantity = quantity;
    }

    // String handling + StringBuilder (MODULE 3)
    public String normalizedName() {
        StringBuilder sb = new StringBuilder();
        for (String part : name.trim().toLowerCase().split("\\s+")) {
            if (!part.isEmpty()) {
                sb.append(Character.toUpperCase(part.charAt(0)))
                  .append(part.substring(1))
                  .append(" ");
            }
        }
        return sb.toString().trim();
    }

    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }

    public abstract String getCategory();

    @Override
    public String toString() {
        return String.format("%-15s x%-3d  [%s]", normalizedName(), quantity, getCategory());
    }

    // Interface implementation (MODULE 5: polymorphism)
    @Override
    public double applyDiscount(double totalCost, int percent) {
        return totalCost - (totalCost * percent / 100.0);
    }
}

// Subclass for perishable items (MODULE 5: inheritance)
class PerishableItem extends GroceryItem {
    private String expiryDate;

    public PerishableItem(String name, int quantity, String expiryDate) throws InvalidQuantityException {
        super(name, quantity);
        this.expiryDate = expiryDate;
    }

    @Override
    public String getCategory() {
        return "Perishable (Expires: " + expiryDate + ")";
    }
}

// Subclass for non-perishable items
class NonPerishableItem extends GroceryItem {
    private int shelfLifeMonths;

    public NonPerishableItem(String name, int quantity, int shelfLifeMonths) throws InvalidQuantityException {
        super(name, quantity);
        this.shelfLifeMonths = shelfLifeMonths;
    }

    @Override
    public String getCategory() {
        return "Non-Perishable (" + shelfLifeMonths + " months)";
    }
}

// --------------------------------------------------------
// MODULE 6: Custom Exceptions & Exception Hierarchy
// --------------------------------------------------------

class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) {
        super(message);
    }
}

class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String message) {
        super(message);
    }
}

class InvalidItemNameException extends Exception {
    public InvalidItemNameException(String message) {
        super(message);
    }
}

// --------------------------------------------------------
// MODULE 2, 3, 5, 6: Collections, Arrays, Recursion, Bitwise
// --------------------------------------------------------

// Generic utility class (MODULE 6: Generics)
class Box<T> {
    private T value;
    public Box(T value) { this.value = value; }
    public T get() { return value; }
    public void set(T value) { this.value = value; }
}

// Main data structure using Collections & Generics
class GroceryList implements Serializable {
    // Collections Framework (MODULE 6): List, Map, Set
    private List<GroceryItem> items = new ArrayList<>();
    private Map<String, GroceryItem> itemMap = new HashMap<>();

    public void addItem(GroceryItem item) {
        items.add(item);
        itemMap.put(item.getName().toLowerCase(), item);
    }

    public void removeItem(String name) throws ItemNotFoundException {
        String key = name.toLowerCase();
        GroceryItem removed = itemMap.remove(key);
        if (removed == null) throw new ItemNotFoundException("Item not found: " + name);
        items.remove(removed);
    }

    public void updateQuantity(String name, int newQty)
            throws ItemNotFoundException, InvalidQuantityException {
        GroceryItem item = searchItem(name);
        item.setQuantity(newQty);
    }

    // Searching using Map (O(1)) (MODULE 2: searching techniques)
    public GroceryItem searchItem(String name) throws ItemNotFoundException {
        GroceryItem item = itemMap.get(name.toLowerCase());
        if (item == null) throw new ItemNotFoundException("Item not found: " + name);
        return item;
    }

    // 1D array + sorting + binary search (MODULE 2)
    public void showSortedNamesAndBinarySearch(String targetName) {
        if (items.isEmpty()) {
            System.out.println("List is empty. Nothing to sort/search.");
            return;
        }

        String[] names = new String[items.size()];
        for (int i = 0; i < items.size(); i++) {
            names[i] = items.get(i).normalizedName();
        }

        Arrays.sort(names); // built-in QuickSort / TimSort

        System.out.println("Sorted item names (1D array): " + Arrays.toString(names));

        // Binary search (MODULE 2)
        int index = Arrays.binarySearch(names, targetName);
        if (index >= 0) {
            System.out.println("Binary search: \"" + targetName + "\" found at index " + index);
        } else {
            System.out.println("Binary search: \"" + targetName + "\" not found.");
        }
    }

    // 2D array demo – weekly quantities (MODULE 2: 2D arrays)
    public void demoWeeklyMatrix() {
        if (items.isEmpty()) {
            System.out.println("Add items first to see weekly matrix.");
            return;
        }

        int days = 7;
        int[][] weeklyMatrix = new int[items.size()][days]; // rows: items, cols: days

        // Simple pattern: day j quantity = base quantity + j
        for (int i = 0; i < items.size(); i++) {
            int base = items.get(i).getQuantity();
            for (int j = 0; j < days; j++) {
                weeklyMatrix[i][j] = base + j;
            }
        }

        System.out.println("\nSample weekly quantity matrix (2D array): ");
        for (int i = 0; i < items.size(); i++) {
            System.out.print(items.get(i).normalizedName() + ": ");
            System.out.println(Arrays.toString(weeklyMatrix[i]));
        }
    }

    // Recursion to compute total quantity (MODULE 3: recursion)
    public int totalQuantityRecursive() {
        return totalQuantityHelper(0);
    }

    private int totalQuantityHelper(int index) {
        if (index == items.size()) return 0;  // base case
        return items.get(index).getQuantity() + totalQuantityHelper(index + 1);
    }

    // Bitwise operations (MODULE 3: bitwise AND, power of 2)
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0; // classic bitwise trick
    }

    public void displayItems() {
        if (items.isEmpty()) {
            System.out.println("Your grocery list is empty.");
        } else {
            System.out.println("\n--- Current Grocery List ---");
            for (GroceryItem item : items) {
                System.out.println(item);
            }
            System.out.println("Total quantity (recursive): " + totalQuantityRecursive());
            System.out.println("Total items created (static): " + GroceryItem.getTotalItemsCreated());
        }
    }

    public List<GroceryItem> getItems() {
        return items;
    }

    // Exporting a simple report using StringBuilder (MODULE 3)
    public String buildReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Grocery List Report\n");
        sb.append("-------------------\n");
        for (GroceryItem item : items) {
            sb.append(item.toString()).append("\n");
        }
        sb.append("Total quantity (recursive): ").append(totalQuantityRecursive()).append("\n");
        return sb.toString();
    }

    // Get unique categories using Set (MODULE 6)
    public Set<String> getCategories() {
        Set<String> set = new HashSet<>();
        for (GroceryItem item : items) {
            set.add(item.getCategory());
        }
        return set;
    }
}

// --------------------------------------------------------
// MODULE 6: File I/O – binary & text, serialization & streams
// --------------------------------------------------------

class FileHandler {

    // Serialization
    public static void saveToFile(GroceryList list, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
            System.out.println("List saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public static GroceryList loadFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            GroceryList list = (GroceryList) ois.readObject();
            System.out.println("List loaded from " + filename);
            return list;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return new GroceryList();
    }

    // Text file export using FileWriter / BufferedWriter (MODULE 6)
    public static void exportReportToText(GroceryList list, String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            bw.write(list.buildReport());
            System.out.println("Report exported to " + filename);
        } catch (IOException e) {
            System.out.println("Error writing text file: " + e.getMessage());
        }
    }
}

// --------------------------------------------------------
// MODULE 1, 2, 3, 4, 5, 6 – Main program tying everything
// --------------------------------------------------------

public class GroceryListManager {

    // Regex pattern to validate item names (MODULE 3: Regular Expressions)
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z ]+$");

    private static void validateName(String name) throws InvalidItemNameException {
        Matcher m = NAME_PATTERN.matcher(name.trim());
        if (!m.matches()) {
            throw new InvalidItemNameException(
                    "Invalid name. Only alphabets and spaces are allowed.");
        }
    }
     public static void main(String[] args) {
        // Scanner for I/O (MODULE 1: Input)
        Scanner sc = new Scanner(System.in);
        GroceryList list = new GroceryList();
        String serFile = "groceryList.ser";
        String txtFile = "groceryReport.txt";

        // Infinite loop with switch, if/else, try/catch (MODULE 1: control flow)
        while (true) {
            System.out.println("\n================== Grocery List Manager ===================");
            System.out.println("1. Add Perishable Item");
            System.out.println("2. Add Non-Perishable Item");
            System.out.println("3. Remove Item");
            System.out.println("4. Update Quantity");
            System.out.println("5. Search Item");
            System.out.println("6. Display Items");
            System.out.println("7. Save");
            System.out.println("8. Load");
            System.out.println("9. Export Report (Text File)");
            System.out.println("10. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1: {
                        System.out.print("Enter item name: ");
                        String pname = sc.nextLine();
                        validateName(pname);

                        System.out.print("Enter quantity: ");
                        int pqty = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter expiry date (dd-mm-yyyy): ");
                        String expiry = sc.nextLine();

                        GroceryItem item = new PerishableItem(pname, pqty, expiry);
                        list.addItem(item);
                        System.out.println("Item added.");
                       // demoDiscount(item);
                        break;
                    }
                    case 2: {
                        System.out.print("Enter item name: ");
                        String nname = sc.nextLine();
                        validateName(nname);

                        System.out.print("Enter quantity: ");
                        int nqty = sc.nextInt();
                        System.out.print("Enter shelf life (months): ");
                        int shelf = sc.nextInt();
                        sc.nextLine();

                        GroceryItem item = new NonPerishableItem(nname, nqty, shelf);
                        list.addItem(item);
                        System.out.println("Item added.");
                        break;
                    }
                    case 3: {
                        System.out.print("Enter item name to remove: ");
                        String rname = sc.nextLine();
                        list.removeItem(rname);
                        System.out.println("Item removed.");
                        break;
                    }
                    case 4: {
                        System.out.print("Enter item name to update: ");
                        String uname = sc.nextLine();
                        System.out.print("Enter new quantity: ");
                        int newQty = sc.nextInt();
                        sc.nextLine();

                        list.updateQuantity(uname, newQty);
                        System.out.println("Quantity updated.");
                        break;
                    }
                    case 5: {
                        System.out.print("Enter item name to search: ");
                        String sname = sc.nextLine();
                        GroceryItem found = list.searchItem(sname);
                        System.out.println("Found: " + found);
                       // demoDiscount(found);
                        break;
                    }
                    case 6:
                        list.displayItems();
                        break;
                    case 7:
                        FileHandler.saveToFile(list, serFile);
                        break;
                    case 8:
                        list = FileHandler.loadFromFile(serFile);
                        break;
                    case 9:
                        FileHandler.exportReportToText(list, txtFile);
                        break;
                    case 10:
                        System.out.println("Goodbye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine(); // clear buffer
            } catch (ItemNotFoundException | InvalidQuantityException | InvalidItemNameException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

}
