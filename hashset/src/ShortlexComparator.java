import java.util.Comparator;

/** shorter strings first; same length: case-insensitive order */
public class ShortlexComparator implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        int lengthCmp = Integer.compare(s1.length(), s2.length());
        if (lengthCmp != 0) return lengthCmp;
        return String.CASE_INSENSITIVE_ORDER.compare(s1, s2);
    }
}
