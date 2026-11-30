class Solution {
    public int minimumPairRemoval(int[] nums) {
        ArrayList<Long> list = new ArrayList<>();

        for (int num : nums) {
            list.add((long) num);
        }

        int count = 0;

        while (true) {
            boolean sorted = true;

            for (int i = 0; i < list.size() - 1; i++) {
                if (list.get(i) > list.get(i + 1)) {
                    sorted = false;
                    break;
                }
            }

            if (sorted) {
                return count;
            }

            long minSum = Long.MAX_VALUE;
            int index = 0;

            for (int i = 0; i < list.size() - 1; i++) {
                long sum = list.get(i) + list.get(i + 1);

                if (sum < minSum) {
                    minSum = sum;
                    index = i;
                }
            }

            list.set(index, minSum);
            list.remove(index + 1);

            count++;
        }
    }
}