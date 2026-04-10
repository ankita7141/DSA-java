class twosum {
    public int[] twosum(int[] nums, int target) {
        java.util.HashMap<Integer,Integer> map = new java.util.HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if(map.containsKey(complement)) {
                return new int[]{
                    map.get(complement), i
                };
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }

    public static void main(String[] args) {
        twosum obj = new twosum();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = obj.twosum(nums, target);

        // Print result
        System.out.println(result[0] + ", " + result[1]);
    }
}