class TimeMap {
    Map<String,TreeMap<Integer,String>> mainMap;

    public TimeMap() {
        mainMap= new HashMap<>(); 
    }
    
    public void set(String key, String value, int timestamp) {
        TreeMap<Integer,String> temp;
        if(mainMap.containsKey(key)){
            temp=mainMap.get(key);
            temp.put(timestamp,value);
        }
        else{
            temp=new TreeMap<>();
            temp.put(timestamp,value);
            mainMap.put(key,temp);
        }
    }
    
    public String get(String key, int t) {
        if(!mainMap.containsKey(key))return "";
        Map<Integer,String> temp=mainMap.get(key);
        ArrayList<Integer> list = new ArrayList<>(temp.keySet());
        int st=0,end=list.size()-1,curr=-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(list.get(mid)==t){
                curr=mid;
                break;
            }
            else if(list.get(mid)>t){
                
                end=mid-1;
            }
            else{
                curr=mid;
                st=mid+1;
            }
        }
    if(curr==-1)return "";
    return temp.get(list.get(curr));
    }

    
}
