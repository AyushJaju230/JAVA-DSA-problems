
import java.util.*;

public class RestoreFinishingorder {

    public static int[] recoverOrder(int[] order, int[] friends) {

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < friends.length; i++) {
            set.add(friends[i]);
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int j = 0; j < order.length; j++) {
            if (set.contains(order[j])) {
                ans.add(order[j]);
            }
        }

        int[] result = new int[ans.size()];

        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }

        return result;
    }

    public static void main(String[] args) {

        int[] order = {3, 1, 2, 5, 4};
        int[] friends = {1, 3, 4};

        int[] result = recoverOrder(order, friends);

        System.out.println(Arrays.toString(result));
    }
}

