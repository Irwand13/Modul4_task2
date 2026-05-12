public class EmployeeManagementSystem {

    // =========================================================
    // MAIN PROGRAM
    // =========================================================
    public static void main(String[] args) {

        EmployeeBST bst = new EmployeeBST();

        // =====================================================
        // INSERT EMPLOYEE
        // =====================================================

        bst.insert(new Employee(50, "Andi", "Manager"));
        bst.insert(new Employee(30, "Budi", "Finance"));
        bst.insert(new Employee(70, "Citra", "IT"));
        bst.insert(new Employee(20, "Dewi", "HR"));
        bst.insert(new Employee(40, "Eko", "Marketing"));
        bst.insert(new Employee(60, "Farah", "Operations"));
        bst.insert(new Employee(80, "Gilang", "Security"));

        // =====================================================
        // DISPLAY TREE
        // =====================================================

        bst.inorderTraversal();

        bst.preorderTraversal();

        bst.postorderTraversal();

        // =====================================================
        // SEARCH
        // =====================================================

        System.out.println("\n=== SEARCH EMPLOYEE ===");

        Employee found = bst.search(40);

        if (found != null) {
            System.out.println("Employee Found: " + found);
        } else {
            System.out.println("Employee Not Found");
        }

        // =====================================================
        // MIN & MAX
        // =====================================================

        System.out.println("\n=== MIN & MAX EMPLOYEE ===");

        System.out.println("Minimum ID Employee:");
        System.out.println(bst.findMin());

        System.out.println("\nMaximum ID Employee:");
        System.out.println(bst.findMax());

        // =====================================================
        // DELETE
        // =====================================================

        System.out.println("\n=== DELETE EMPLOYEE ===");

        bst.delete(30);

        System.out.println("Employee with ID 30 deleted.");

        bst.inorderTraversal();
    }
}