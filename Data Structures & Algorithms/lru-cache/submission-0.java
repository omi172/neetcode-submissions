class LRUCache {
    static ArrayList<int[]> cache;
    static int limit;
    public LRUCache(int capacity) {
        cache = new ArrayList<>();
        limit = capacity;
    }
    
    public int get(int key) {
        for(int i = 0;i < cache.size(); i++){
            if(cache.get(i)[0] == key){
                int tmp[] = cache.remove(i);
                cache.add(tmp);
                return tmp[1];
            }
        }
        return -1;
    }
    
    public void put(int key, int value) {
        for(int i = 0 ; i < cache.size(); i++){
            if(cache.get(i)[0] == key){
                int tmp[] = cache.remove(i);
                tmp[1] = value;
                cache.add(tmp);
                return;
            }
        }
        if(limit == cache.size()){
            cache.remove(0);
        }
        cache.add(new int[]{key,value});
    }
}
