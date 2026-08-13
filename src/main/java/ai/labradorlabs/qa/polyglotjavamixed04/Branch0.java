package ai.labradorlabs.qa.polyglotjavamixed04;

import java.util.ArrayList;
import java.util.List;

public class Branch0 {

    private final List<String> items = new ArrayList<>();

    public void add(String item) {
        if (item == null || item.isEmpty()) {
            throw new IllegalArgumentException("item must not be empty");
        }
        items.add(item);
    }

    public List<String> process() {
        List<String> out = new ArrayList<>();
        for (String s : items) {
            out.add(s.trim().toLowerCase());
        }
        return out;
    }

    public int size() {
        return items.size();
    }
}
