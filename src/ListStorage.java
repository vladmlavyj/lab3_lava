import java.util.*;

public class ListStorage extends AbstractStorage {
    private final List<Carriage> list = new ArrayList<>();

    @Override public void add(Carriage c) { list.add(c); }

    @Override public boolean remove(int id) {
        return list.removeIf(c -> c.getId() == id);
    }

    @Override public boolean update(int id, Carriage c) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                list.set(i, c);
                return true;
            }
        }
        return false;
    }

    @Override public Carriage findById(int id) {
        for (Carriage c : list) if (c.getId() == id) return c;
        return null;
    }

    @Override public List<Carriage> getAll() { return new ArrayList<>(list); }
    @Override public void clear() { list.clear(); }
    @Override public int size() { return list.size(); }
    @Override public Iterator<Carriage> iterator() { return list.iterator(); }
}