 import java.util.*;

class Solution {
    public int[] sortedSquares(int[] nums) {

        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();

        // separate negative and positive numbers
        for (int num : nums) {
            if (num >= 0)
                pos.add(num);
            else
                neg.add(num);
        }

        // case 1 : no negative numbers
        if (neg.size() == 0) {
            for (int i = 0; i < pos.size(); i++)
                pos.set(i, pos.get(i) * pos.get(i));

            return pos.stream().mapToInt(Integer::intValue).toArray();
        }

        // case 2 : no positive numbers
        if (pos.size() == 0) {
            for (int i = 0; i < neg.size(); i++)
                neg.set(i, neg.get(i) * neg.get(i));

            Collections.reverse(neg);

            return neg.stream().mapToInt(Integer::intValue).toArray();
        }

        int n1 = pos.size();
        int n2 = neg.size();

        int[] res = new int[n1 + n2];

        // square negatives
        for (int i = 0; i < n2; i++)
            neg.set(i, neg.get(i) * neg.get(i));

        Collections.reverse(neg);

        // square positives
        for (int i = 0; i < n1; i++)
            pos.set(i, pos.get(i) * pos.get(i));

        // merge two sorted arrays
        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (pos.get(i) <= neg.get(j))
                res[k++] = pos.get(i++);
            else
                res[k++] = neg.get(j++);
        }

        while (i < n1)
            res[k++] = pos.get(i++);

        while (j < n2)
            res[k++] = neg.get(j++);

        return res;
    }

    public static void main(String args[]) {
        Scanner s1 = new Scanner(System.in);

        int n = s1.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = s1.nextInt();

        Solution s = new Solution();

        int[] arrq = s.sortedSquares(arr);

        System.out.println(Arrays.toString(arrq));
    }
}