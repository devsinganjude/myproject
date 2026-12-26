import java.util.HashMap;
import java.util.Map;

public class KeyValueStore {
    private final Map<String, String> data = new HashMap<>();
    private final Map<String, Long> expiresAt = new HashMap<>();

    public void set(String key, String value) {
        data.put(key, value);
        expiresAt.remove(key);
    }

    public String get(String key) {
        removeIfExpired(key);
        return data.get(key);
    }

    public boolean delete(String key) {
        removeIfExpired(key);
        expiresAt.remove(key);
        return data.remove(key) != null;
    }

    public boolean expire(String key, long seconds) {
        removeIfExpired(key);
        if (!data.containsKey(key))
            return false;
        expiresAt.put(key, System.currentTimeMillis() + seconds * 1000);
        return true;
    }

    private void removeIfExpired(String key) {
        Long deadline = expiresAt.get(key);
        if (deadline != null && System.currentTimeMillis() >= deadline) {
            data.remove(key);
            expiresAt.remove(key);
        }
    }
}