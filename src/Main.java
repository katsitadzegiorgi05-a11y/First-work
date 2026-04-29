//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            // 1. while ციკლით 3-ზე გამრავლების ტაბულა
            int i = 1;

            while (i <= 10) {
                System.out.println("3*" + i + "=" + (3 * i));
                i++;
            }

            System.out.println("---------------");

            // 2. წინადადების სიგრძე ლუწია თუ კენტი
            String sentence = "Hello Lela";

            if (sentence.length() % 2 == 0) {
                System.out.println("ლუწი");
            } else {
                System.out.println("კენტი");
            }

            System.out.println("---------------");

            // 3. მასივის ელემენტების დაბეჭდვა, გარდა მეხუთე პოზიციისა
            int[] arr = {10, 20, 30, 40, 50, 60, 70};

            for (int j = 0; j < arr.length; j++) {
                if (j == 4) {
                    continue;
                }

                System.out.println(arr[j]);
            }

            System.out.println("----------------");

            // 4. for ციკლით ხმოვანების დათვლა
            String text = "hello lela";
            int vowelCount = 0;

            for (int k = 0; k < text.length(); k++) {
                char c = text.charAt(k);

                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowelCount++;
                }
            }

            System.out.println("ხმოვანების რაოდენობა: " + vowelCount);

            System.out.println("----------------");

            // 5. while ციკლით თანხმოვნების დათვლა
            String word = "hello lela";
            int consonantCount = 0;
            int m = 0;

            while (m < word.length()) {
                char c = word.charAt(m);

                if (c >= 'a' && c <= 'z') {
                    if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u') {
                        consonantCount++;
                    }
                }

                m++;
            }

            System.out.println("თანხმოვნების რაოდენობა: " + consonantCount);

        }
    }