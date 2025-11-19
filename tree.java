public class tree {
    node root;

    // Insert berdasarkan nilai
    public void insert(String nama, int nilai) {
        root = insertRec(root, nama, nilai);
    }

    private node insertRec(node r, String nama, int nilai) {
        if (r == null) return new node(nama, nilai);

        if (nilai < r.nilai) r.left = insertRec(r.left, nama, nilai);
        else r.right = insertRec(r.right, nama, nilai);

        return r;
    }

    public void inorder() {
        System.out.println("|       NAMA BUNGA     |  NILAI  |");
        System.out.println("|----------------------|---------|");
        inorderRec(root);
    }

    private void inorderRec(node r) {
        if (r == null) return;
        inorderRec(r.left);
        System.out.printf("| %-20s | %-7d |\n", r.nama, r.nilai);
        inorderRec(r.right);
    }

    public void minValue() {
        if (root == null) {
            System.out.println("Tree kosong.");
            return;
        }
        node temp = root;
        while (temp.left != null) {
            temp = temp.left;
        }
        System.out.println("\nBUNGA DENGAN NILAI TERKECIL");
        System.out.println(temp.nama + " (" + temp.nilai + ")");
    }

    public node cariNilai(int nilai) {
        return cariRec(root, nilai);
    }

    public node cariRec(node r, int nilai) {
        if (r == null) return null;
        if (r.nilai == nilai) return r;

        if (nilai < r.nilai)
            return cariRec(r.left, nilai);
        else
            return cariRec(r.right, nilai);
    }

    public void tampilBunga(int nilai) {
        node hasil = cariNilai(nilai);
        if (hasil != null) {
            System.out.println(hasil.nama + " (" + hasil.nilai + ")");
        }
    }
}
