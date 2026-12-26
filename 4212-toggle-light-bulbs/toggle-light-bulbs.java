class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer>set=new TreeSet<>();
        for(int i:bulbs){
            if(set.contains(i)){
                set.remove(i);
            }
            else{
                set.add(i);
            }
        }
        List<Integer>list=new ArrayList<>();
        for(int i:set){
          list.add(i);
        }
        return list;
    }
}