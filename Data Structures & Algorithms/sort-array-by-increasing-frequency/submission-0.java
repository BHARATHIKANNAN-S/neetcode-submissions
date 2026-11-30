
class Solution {
    public int[] frequencySort(int[] nums) {

        Map<Integer, Integer> map = new TreeMap<>();

        // Step 1: Count frequency
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        int n = map.size();
        int arr[] = new int[n];
        int frq[] = new int[n];

        int k = 0;

        for (int key : map.keySet()) {
            arr[k] = key;
            frq[k] = map.get(key);
            k++;
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                if (frq[i] > frq[j] ||
                   (frq[i] == frq[j] && arr[i] < arr[j])) {

                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                    int t = frq[i];
                    frq[i] = frq[j];
                    frq[j] = t;
                }
            }
        }

       
        int ans[] = new int[nums.length];
        int index = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < frq[i]; j++) {
                ans[index++] = arr[i];
            }
        }

        return ans;
    }
}
