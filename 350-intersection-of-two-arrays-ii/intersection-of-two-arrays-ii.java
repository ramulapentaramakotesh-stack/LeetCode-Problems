class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map1 = new HashMap<>();
        HashMap<Integer,Integer> map2 = new HashMap<>();
        
        for (int i = 0; i < nums1.length; i++) {
            map1.put(nums1[i], map1.getOrDefault(nums1[i], 0) + 1);
        
        }

        for (int i = 0; i < nums2.length; i++) {
            map2.put(nums2[i], map2.getOrDefault(nums2[i], 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        int n = Math.min(nums1.length, nums2.length);
        
        int key,freq;
        for(Map.Entry<Integer,Integer> entry : map1.entrySet()) {
            key = entry.getKey();
            freq=entry.getValue();
            if(map2.containsKey(key)) {
            if(freq == map2.get(key)) {
                freq = freq;
                }
            else {
                freq = Math.min(freq,map2.get(key));
            }
            for(int i = 0;i<freq;i++) {
                    list.add(key);
        }
        }
        }
int arr[] = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }
        return arr;

    }

}
