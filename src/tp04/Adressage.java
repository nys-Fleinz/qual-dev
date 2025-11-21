package tp04;

public class Adressage implements Hashage {
    private String[] table;

    @Override
    public boolean isEmpty() {
        return table.length==0;
    }

    @Override
    public void clear() {

    }

    @Override
    public boolean add(String key) {
        return false;
    }

    @Override
    public boolean contains(String key) {
        return false;
    }

    @Override
    public boolean remove(String key) {
        return false;
    }

    @Override
    public int size() {
        return 0;
    }
}
