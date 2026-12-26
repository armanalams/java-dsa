class Solution {
   
        public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // Bulbs are numbered 1 to 100; index 0 is unused
        boolean[] isOn = new boolean[101];
        
        // Flip the state of each bulb encountered
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }
        
        // Collect all bulbs that remain ON in ascending order
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }
        
        return result;
        
    }
}
