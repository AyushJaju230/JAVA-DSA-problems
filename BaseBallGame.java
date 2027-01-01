
public class BaseBallGame {
    public static void main(String[] args) {
        BaseBallGame solution = new BaseBallGame();
        String[] operations = {"5", "2", "C", "D", "+"};
        int result = solution.calPoints(operations);
        System.out.println("The total points are: " + result);
    }

    public int calPoints(String[] operations) {
        int record[] = new int[1000];
        int index = 0;
        int n = operations.length;

        for(int i = 0; i < n; i++) {
            if(!operations[i].equals("C") &&
               !operations[i].equals("D") &&
               !operations[i].equals("+")) {
                record[index] = Integer.parseInt(operations[i]);
                index++;
            }
            else if(operations[i].equals("C")) {
                index--;
            }
            else if(operations[i].equals("D")) {
                record[index] = 2 * record[index-1];
                index++;
            }
            else if(operations[i].equals("+")) {
                record[index] = record[index-1] + record[index-2];
                index++;
            }
        }
        int sum = 0;
        for(int j = 0; j < index; j++) {
            sum = sum + record[j];
        }
        return sum;
    }
}
