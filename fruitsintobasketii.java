
public class fruitsintobasketii {

    public static int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int n = fruits.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            int placed = 0;

            for (int j = 0; j < n; j++) {
                if (baskets[j] != -1 && baskets[j] >= fruits[i]) {
                    baskets[j] = -1;
                    placed = 1;
                    break;
                }
            }

            if (placed == 0) {
                ans++;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] fruits = {4, 2, 5};
        int[] baskets = {2, 5, 3};

        int result = numOfUnplacedFruits(fruits, baskets);

        System.out.println("Unplaced fruits: " + result);
    }
}
