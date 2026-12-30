//(1)

// class Solution {
//     public String kthDistinct(String[] arr, int k) {
//         if (k > arr.length) {
//             return "";
//         }
//         Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
//         for (int i = 0; i < arr.length; i++) {
//             if (linkedHashMap.containsKey(arr[i])) {
//                 linkedHashMap.put(arr[i], linkedHashMap.get(arr[i]) + 1);

//             } else {
//                 linkedHashMap.put(arr[i], 1);

//             }

//         }
//         int count = 0;
//         for (String str : linkedHashMap.keySet()) {
//             if (linkedHashMap.get(str) == 1) {
//                 count++;
//                 if (count == k) {
//                     return str;
//                 }

//             }

//         }
//         return "";

//     }
// }

//(2)
class Solution {
    public String kthDistinct(String[] arr, int k) {
        if (k > arr.length) {
            return "";
        }

        Set<String> distinct = new LinkedHashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String s : arr) {
            if (!duplicates.contains(s) && !distinct.add(s)) {
                distinct.remove(s);
                duplicates.add(s);
            }
        }

        // Quick exit if there aren't enough distinct strings
        if (distinct.size() < k) {
            return "";
        }

        // Iterate directly over LinkedHashSet (already in insertion order)
        for (String s : distinct) {
            if (--k == 0) {
                return s;
            }
        }

        return "";
    }
}