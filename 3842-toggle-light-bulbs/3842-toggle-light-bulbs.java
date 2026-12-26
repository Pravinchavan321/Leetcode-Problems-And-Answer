class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int arrList[] = new int[101];

        for (int i = 0; i < bulbs.size(); i++) {
            if (arrList[bulbs.get(i)] == 0) {
                arrList[bulbs.get(i)] = 1;

            } else {
                arrList[bulbs.get(i)] = 0;

            }

        }
        List<Integer> resList = new ArrayList<>();
        for (int i = 0; i < arrList.length; i++) {
            if (arrList[i] == 1) {
                resList.add(i);

            }
        }

        return resList;

    }
}