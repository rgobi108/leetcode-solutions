class Solution {
    public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        List<List<Integer>> ret = new ArrayList<>();

        for (int i = 0; i < items1.length; i++) {
            int totalweight = items1[i][1];

            for (int j = 0; j < items2.length; j++) {
                if (items1[i][0] == items2[j][0]) {
                    totalweight += items2[j][1];
                    break;
                }
            }

            ret.add(Arrays.asList(items1[i][0], totalweight));
        }

        for (int i = 0; i < items2.length; i++) {
            boolean found = false;

            for (int j = 0; j < items1.length; j++) {
                if (items2[i][0] == items1[j][0]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                ret.add(Arrays.asList(items2[i][0], items2[i][1]));
            }
        }

        ret.sort((a, b) -> Integer.compare(a.get(0), b.get(0)));

        return ret;
    }
}