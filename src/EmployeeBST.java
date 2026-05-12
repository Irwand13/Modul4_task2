// =========================================================
// EMPLOYEE BST
// =========================================================
class EmployeeBST {

    private BSTNode root;

    // =====================================================
    // INSERT
    // =====================================================
    public void insert(Employee employee) {
        root = insertRec(root, employee);
    }

    private BSTNode insertRec(BSTNode root, Employee employee) {

        if (root == null) {
            return new BSTNode(employee);
        }

        if (employee.compareTo(root.data) < 0) {
            root.left = insertRec(root.left, employee);

        } else if (employee.compareTo(root.data) > 0) {
            root.right = insertRec(root.right, employee);
        }

        return root;
    }

    // =====================================================
    // SEARCH
    // =====================================================
    public Employee search(int employeeId) {
        BSTNode result = searchRec(root, employeeId);

        if (result != null)
            return result.data;

        return null;
    }

    private BSTNode searchRec(BSTNode root, int employeeId) {

        if (root == null)
            return null;

        if (root.data.employeeId == employeeId)
            return root;

        if (employeeId < root.data.employeeId) {
            return searchRec(root.left, employeeId);
        }

        return searchRec(root.right, employeeId);
    }

    // =====================================================
    // DELETE
    // =====================================================
    public void delete(int employeeId) {
        root = deleteRec(root, employeeId);
    }

    private BSTNode deleteRec(BSTNode root, int employeeId) {

        if (root == null)
            return root;

        if (employeeId < root.data.employeeId) {

            root.left = deleteRec(root.left, employeeId);

        } else if (employeeId > root.data.employeeId) {

            root.right = deleteRec(root.right, employeeId);

        } else {

            // CASE 1 : NO CHILD / ONE CHILD

            if (root.left == null)
                return root.right;

            if (root.right == null)
                return root.left;

            // CASE 2 : TWO CHILDREN

            Employee successor = findMin(root.right);

            root.data = successor;

            root.right = deleteRec(
                    root.right,
                    successor.employeeId
            );
        }

        return root;
    }

    // =====================================================
    // FIND MIN
    // =====================================================
    public Employee findMin() {

        if (root == null)
            return null;

        return findMin(root);
    }

    private Employee findMin(BSTNode root) {

        while (root.left != null) {
            root = root.left;
        }

        return root.data;
    }

    // =====================================================
    // FIND MAX
    // =====================================================
    public Employee findMax() {

        if (root == null)
            return null;

        return findMax(root);
    }

    private Employee findMax(BSTNode root) {

        while (root.right != null) {
            root = root.right;
        }

        return root.data;
    }

    // =====================================================
    // INORDER TRAVERSAL
    // =====================================================
    public void inorderTraversal() {

        System.out.println("\n=== INORDER TRAVERSAL ===");

        inorderRec(root);

        System.out.println();
    }

    private void inorderRec(BSTNode root) {

        if (root != null) {

            inorderRec(root.left);

            System.out.println(root.data);

            inorderRec(root.right);
        }
    }

    // =====================================================
    // PREORDER TRAVERSAL
    // =====================================================
    public void preorderTraversal() {

        System.out.println("\n=== PREORDER TRAVERSAL ===");

        preorderRec(root);

        System.out.println();
    }

    private void preorderRec(BSTNode root) {

        if (root != null) {

            System.out.println(root.data);

            preorderRec(root.left);

            preorderRec(root.right);
        }
    }

    // =====================================================
    // POSTORDER TRAVERSAL
    // =====================================================
    public void postorderTraversal() {

        System.out.println("\n=== POSTORDER TRAVERSAL ===");

        postorderRec(root);

        System.out.println();
    }

    private void postorderRec(BSTNode root) {

        if (root != null) {

            postorderRec(root.left);

            postorderRec(root.right);

            System.out.println(root.data);
        }
    }
}
