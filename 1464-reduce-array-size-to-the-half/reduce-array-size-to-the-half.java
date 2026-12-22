class Solution {
    public int minSetSize(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list, Collections.reverseOrder());
        int count = 0;
        int removed = 0;
        for (int i = 0; i < list.size(); i++) {
            removed += list.get(i);
            count++;
            if (removed >= arr.length / 2) {
                break;
            }
        }
        return count;
    }
}