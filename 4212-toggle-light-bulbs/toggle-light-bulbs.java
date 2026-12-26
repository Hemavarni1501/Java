class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            m.put(bulbs.get(i),m.getOrDefault(bulbs.get(i),0)+1);
        }
        List<Integer> l=new ArrayList<>();
        for(Map.Entry<Integer,Integer> e:m.entrySet()){
            if(e.getValue()%2!=0){
                l.add(e.getKey());
            }
        }
        Collections.sort(l);
        return l;
    }
}