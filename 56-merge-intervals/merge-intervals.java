class Solution {
        public int[][] merge(int[][] intervals){
            if(intervals == null || intervals.length == 0){
                return new int[0][];
            }
        
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        List<int[]> ans = new ArrayList<>();

        ans.add(new int[]{intervals[0][0], intervals[0][1]});

        for(int i = 1; i < intervals.length; i++){
            int[] curr = intervals[i];
            int[] last = ans.get(ans.size() - 1);

            if(curr[0] <= last[1]){
                last[1] = Math.max(last[1], curr[1]);
            }else{
                ans.add(new int[]{curr[0], curr[1]});
            }
        }
    
    return ans.toArray(new int[ans.size()][]);
        }
}