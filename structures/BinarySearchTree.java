package structures;

public class BinarySearchTree<T> {

    private class Node {
        int key;
        T data;
        Node left;
        Node right;

        Node(int key, T data) {
            this.key = key;
            this.data = data;
        }
    }

    private Node root;
    private int countNodes;

    public boolean isEmpty() {
        return root == null;
    }

 //إضافة عنصر
    public boolean insert(int key, T data) {
        Node newNode = new Node(key, data);
        if (isEmpty()) {
            root = newNode;
            countNodes++;
            return true;
        }
        Node current = root;
        while (true) {
            if (key < current.key) {
                if (current.left == null) {
                    current.left = newNode;
                    countNodes++;
                    return true;
                }
                current = current.left;
            } else if (key > current.key) {
                if (current.right == null) {
                    current.right = newNode;
                    countNodes++;
                    return true;
                }
                current = current.right;
            } else {
                return false;
            }
        }
    }

    // بحث: O(log n) متوسط، O(n) أسوأ حالة
    //دالة التّحقّق لأنّه لو كانت العقدة الموجودة فارغة من البيانات لن تتميّز عن غير الموجودة
    public T search(int key) {
        Node node = findNode(key);
        return (node == null) ? null : node.data;
    }

    public boolean contains(int key) {
        return findNode(key) != null;
    }

    private Node findNode(int key) {
        Node current = root;
        while (current != null) {
            if (key == current.key) {
                return current;
            }
            current = (key < current.key) ? current.left : current.right;
        }
        return null;
    }

    public void delete(int key){
        root=deleteRecursive(root,key);
    }
    private Node deleteRecursive(Node root, int key) {

        if (root == null) {
            return null;
        }

        //البحث في الفرع الأيسر للشّجرة
        if (key < root.key) {
            root.left = deleteRecursive(root.left, key);
        }

        // البحث في الفرع الأيمن للشّجرة
        else if (key > root.key) {
            root.right = deleteRecursive(root.right, key);
        }

        // العقدة وجدت
        else {

            // حالة عدم وجود أبناء
            if (root.left == null && root.right == null) {
                countNodes--;
                return null;
            }

            // حالة وجود ابن واحد أيمن
            else if (root.left == null) {
                countNodes--;
                return root.right;
            }

            // حالة وجود ابن واحد أيسر
            else if (root.right == null) {
                countNodes--;
                return root.left;
            }

            // حالة وجود ابنين
            else {
                Node current2 = findMin(root.right);

                root.key = current2.key;
                root.data=current2.data;
                root.right = deleteRecursive(root.right, current2.key);
            }
        }

        return root;
    }

    public Node findMin(Node root) {

        if (root.left == null) {
            return root;
        }

        return findMin(root.left);
    }

    // أكبر مفتاح: O(n)
    public Node findMax(Node root) {
        if (root.right == null) return root;
        return findMax(root.right);
    }

    // ---------- المرور (كلها O(n)) ----------

    public void preorder() {
        preorderRec(root);
    }

    private void preorderRec(Node current) {
        if (current == null) return;
        System.out.println(current.data);
        preorderRec(current.left);
        preorderRec(current.right);
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node current) {
        if (current == null) return;
        inorderRec(current.left);
        System.out.println(current.data);
        inorderRec(current.right);
    }

    public void postorder() {
        postorderRec(root);
    }

    private void postorderRec(Node current) {
        if (current == null) return;
        postorderRec(current.left);
        postorderRec(current.right);
        System.out.println(current.data);
    }



    //إيجاد طول الشّجرة
    public int height() {
        return heightRec(root);
    }
    //إيجاد طول الشّجرة
    private int heightRec(Node node) {
        if (node == null) return 0;
        return Math.max(heightRec(node.left), heightRec(node.right)) + 1;
    }

    // عدد الأوراق (leaves): مفيد لشرح الجذر والأوراق والعقد الداخلية
    public int countLeaves() {
        return countLeavesRec(root);
    }

    private int countLeavesRec(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeavesRec(node.left) + countLeavesRec(node.right);
    }

    public int getCountNodes() {
        return countNodes;
    }

}
