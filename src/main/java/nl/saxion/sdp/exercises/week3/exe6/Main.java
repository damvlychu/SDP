package nl.saxion.sdp.exercises.week3.exe6;

public class Main {
    public static void main(String[] args) {

        Die<Integer> d6 = new Die<>(new Integer[]{1, 2, 3, 4, 5, 6});
        Die<String> names = new Die<>(new String[]{"Alice", "Bob", "Charlie"});
        Die<Character> letters = new Die<>(new Character[]{'A', 'B', 'C'});

        System.out.println("Integer die:");
        for (int i = 0; i < 10; i++) {
            System.out.print(d6.roll() + " ");
        }

        System.out.println("\n\nString die:");
        for (int i = 0; i < 10; i++) {
            System.out.print(names.roll() + " ");
        }

        System.out.println("\n\nChar die:");
        for (int i = 0; i < 10; i++) {
            System.out.print(letters.roll() + " ");
        }
    }
}
