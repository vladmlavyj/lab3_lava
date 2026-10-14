import java.util.Iterator;
import java.util.List;

public abstract class AbstractStorage implements Iterable<Carriage> {
    public abstract void add(Carriage carriage);
    public abstract boolean update(int id, Carriage carriage);
    public abstract boolean remove(int id);
    public abstract Carriage findById(int id);
    public abstract List<Carriage> getAll();
    public abstract void clear();
    public abstract int size();
    public abstract Iterator<Carriage> iterator();
}