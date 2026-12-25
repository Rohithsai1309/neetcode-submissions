class TimeMap {
    Map<String,TreeMap<Integer,String>> mainMap;
    Map<String,ArrayList<Integer>> keyMap;

    public TimeMap() {
        mainMap= new HashMap<>(); 
        keyMap=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        TreeMap<Integer,String> temp;
        ArrayList<Integer> temp1=new ArrayList<>();
        if(mainMap.containsKey(key)){
            temp=mainMap.get(key);
            temp.put(timestamp,value);
            keyMap.get(key).add(timestamp);
        }
        else{
            temp=new TreeMap<>();
            temp.put(timestamp,value);
            mainMap.put(key,temp);
            temp1.add(timestamp);
            keyMap.put(key,temp1);
        }
    }
    
    public String get(String key, int t) {
        if(!mainMap.containsKey(key))return "";
        Map<Integer,String> temp=mainMap.get(key);
        ArrayList<Integer> list = keyMap.get(key);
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
