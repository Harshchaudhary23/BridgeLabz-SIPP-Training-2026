import java.util.*;
public class WarehouseManager {

    public static Map<String, Object> processAndRotateStock(int[] stock, int k) {
        Map<String, Object> report = new HashMap<>();

        if (stock == null || stock.length == 0) {
            report.put("message", "Warehouse is empty.");
            return report;
        }

        int n = stock.length;
        int max = stock[0];
        int min = stock[0];
        int totalStock = 0;

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int quantity : stock) {
            if (quantity > max) max = quantity;
            if (quantity < min) min = quantity;

            totalStock += quantity;

            if (!seen.add(quantity)) {
                duplicates.add(quantity);
            }
        }

        int actualK = k % n; 
        int[] rotatedStock = new int[n];

        System.arraycopy(stock, n - actualK, rotatedStock, 0, actualK);
        System.arraycopy(stock, 0, rotatedStock, actualK, n - actualK);

        report.put("maxStock", max);
        report.put("minStock", min);
        report.put("totalStock", totalStock);
        report.put("hasDuplicates", !duplicates.isEmpty());
        report.put("duplicateValues", duplicates);
        report.put("originalStock", stock);
        report.put("rotatedStock", rotatedStock);

        return report;
    }

    public static void main(String[] args) {
        int[] currentStock = {120, 45, 80, 120, 310, 45, 150};
        int shiftRotation = 2;

        Map<String, Object> report = processAndRotateStock(currentStock, shiftRotation);

        System.out.println("Total Stock: " + report.get("totalStock"));
        System.out.println("Max Stock: " + report.get("maxStock"));
        System.out.println("Min Stock: " + report.get("minStock"));
        System.out.println("Has Duplicates: " + report.get("hasDuplicates"));
        System.out.println("Duplicate Quantities: " + report.get("duplicateValues"));
        System.out.println("Original Array: " + Arrays.toString((int[]) report.get("originalStock")));
        System.out.println("Rotated Array: " + Arrays.toString((int[]) report.get("rotatedStock")));
    }
}