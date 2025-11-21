package tp04;

import java.util.LinkedList;

public class Chainage implements Hashage {
    public static final int DEFAULT_LENGTH = 17;
    private LinkedList<String>[] table;

    @SuppressWarnings("unchecked")
    public Chainage() {
        this.table = (LinkedList<String>[]) new LinkedList[DEFAULT_LENGTH];
        for (int i = 0; i <DEFAULT_LENGTH; i++) {
            this.table[i] = new LinkedList<String>();
        }
    }

    @Override
    public boolean isEmpty() {
        for(LinkedList<String> ll: table) {
            if (!ll.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void clear() {
        for(LinkedList<String> ll: table) {
            ll.clear();
        }
    }

    @Override
    public boolean add(String key) {
        int hashCode = Math.abs(key.hashCode());
        int i = hashCode % DEFAULT_LENGTH;
        int count = 1;
        while(!table[i].isEmpty()) {
            i = (i+count^2) % DEFAULT_LENGTH;
            count = count + 1;
            if(count>= DEFAULT_LENGTH) {
                return table[hashCode % DEFAULT_LENGTH].add(key);
            }
        }
        return table[i].add(key);
    }

    @Override
    public boolean contains(String key) {
        int hashCode = Math.abs(key.hashCode());
        int i = hashCode % DEFAULT_LENGTH;
        int count = 1;
        while(true) {
            if(table[i].contains(key)) return true;
            if(table[i].isEmpty()) return false;
            i = (hashCode() + count^2)%DEFAULT_LENGTH;
            count = count+1;
        }
    }

    @Override
    public boolean remove(String key) {
        if(!this.contains(key)) return false;
        int hashCode = Math.abs(key.hashCode());
        int i = hashCode % DEFAULT_LENGTH;
        int count = 1;
        while(true) {
            if(table[i].contains(key)) {
                table[i].remove(key);
                return true;
            }
            if(table[i].isEmpty()) return false;
            i = (hashCode() + count^2)%DEFAULT_LENGTH;
            count = count+1;
        }
    }

    @Override
    public int size() {
        int size=0;
        if(this.isEmpty()) return 0;
        for (LinkedList<String> ll: table) {
            size = size + ll.size();
        }
        return size;
    }

    @Override
    public String toString() {
        String res = "Table:\n";

        for (LinkedList<String> ll: table) {
            res=res+"[\n\t{\n";
            for (String s: ll) {
                res=res+"\t\t\""+s+"\"\n";
            }
            res=res+"\t}\n],\n";
        }

        return res;
    }
}
