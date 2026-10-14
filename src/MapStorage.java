import java.util.*;

public class MapStorage extends AbstractStorage {
    private final Map<Integer, Carriage> map = new LinkedHashMap<>();

    @Override public void add(Carriage c) { map.put(c.getId(), c); }

    @Override public boolean update(int id, Carriage c) {
        if (!map.containsKey(id)) return false;
        map.remove(id);
        map.put(c.getId(), c);
        return true;
    }

    @Override public boolean remove(int id) { return map.remove(id) != null; }

    @Override public Carriage findById(int id) { return map.get(id); }

    @Override public List<Carriage> getAll() { return new ArrayList<>(map.values()); }
    @Override public void clear() { map.clear(); }
    @Override public int size() { return map.size(); }
    @Override public Iterator<Carriage> iterator() { return map.values().iterator(); }
}