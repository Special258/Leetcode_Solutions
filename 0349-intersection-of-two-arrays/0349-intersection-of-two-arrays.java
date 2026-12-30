class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums2);
        Arrays.sort(nums1);
        List<Integer> x = new ArrayList<>();
        int i = 0, j = 0;
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] == nums2[j]) {
                if (x.size() == 0 || x.get(x.size() - 1) != nums1[i]) {
                    x.add(nums1[i]);
                }
                i++;
                j++;
            } else if (nums1[i] < nums2[j]) i++;
            else j++;
        }
        int[] r = new int[x.size()];
        for (int k = 0; k < r.length; k++) r[k] = x.get(k);
        return r;
    }
}