public class Main {
    public static void main(String[] args) {
        Turtle j = new Turtle();
        j.down();

        for (int i = 0; i < 5; i++) {
            j.forward(40);
            j.right(144);
        }

        j.up();
        j.right(90);
        j.forward(95);
        j.right(90);
        j.forward(20);
        j.right(180);
        j.down();

        j.forward(80);
        j.left(120);
        j.forward(80);
        j.left(120);
        j.forward(80);
        j.left(120);

        j.up();
        j.right(90);
        j.forward(105);
        j.right(90);
        j.forward(20);
        j.right(180);
        j.down();

        j.forward(120);
        j.left(120);
        j.forward(120);
        j.left(120);
        j.forward(120);
        j.left(120);

        j.up();
        j.right(90);
        j.forward(140);
        j.right(90);
        j.forward(20);
        j.right(180);
        j.down();

        j.forward(160);
        j.left(120);
        j.forward(160);
        j.left(120);
        j.forward(160);
        j.left(120);

        j.up();
        j.forward(65);
        j.down();

        j.forward(30);
        j.right(90);
        j.forward(40);
        j.right(90);
        j.forward(30);
        j.right(90);
        j.forward(40);

        j.up();
    }
}