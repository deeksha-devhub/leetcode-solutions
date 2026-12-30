import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {

        ArrayList<Integer> result = new ArrayList<>();

        while (left <= right) {

            int temp = left;
            boolean isSelfDividing = true;

            while (temp > 0) {

                int remainder = temp % 10;

                if (remainder == 0 || left % remainder != 0) {
                    isSelfDividing = false;
                    break;
                }

                temp = temp / 10;
            }

            if (isSelfDividing) {
                result.add(left);
            }

            left++;
        }

        return result;
    }
}