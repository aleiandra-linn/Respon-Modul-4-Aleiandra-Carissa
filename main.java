public class main {
    public static void main(String[] args) {
        tree t = new tree();

        t.insert("Lavender", 20);
        t.insert("Melati", 30);
        t.insert("Tulip", 40);
        t.insert("Mawar", 50);
        t.insert("Dahlia", 60);
        t.insert("Anggrek", 70);
        t.insert("Sakura", 80);

        t.inorder();
        t.minValue();

        System.out.println("\n=== BUNGA BERDASARKAN NILAI ===");
        t.tampilBunga(20);   // Lavender
        t.tampilBunga(40);   // Tulip
        t.tampilBunga(60);   // Dahlia
        t.tampilBunga(80);   // Sakura

        System.out.println("MBAK RANIA SUKA BUNGA ANGGREK");
    }
}
