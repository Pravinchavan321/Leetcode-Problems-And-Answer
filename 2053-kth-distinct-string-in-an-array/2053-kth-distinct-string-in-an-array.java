class Solution {
    public String kthDistinct(String[] arr, int k) {
        if (k > arr.length) {
            return "";
        }
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (linkedHashMap.containsKey(arr[i])) {
                linkedHashMap.put(arr[i], linkedHashMap.get(arr[i]) + 1);

            } else {
                linkedHashMap.put(arr[i], 1);

            }

        }
        int count = 0;
        for (String str : linkedHashMap.keySet()) {
            if (linkedHashMap.get(str) == 1) {
                count++;
                if (count == k) {
                    return str;
                }

            }

        }
        return "";

    }
}