import java.util.*;

public class Lab08 {

    /** smaller sets first; same size: compare sorted elements left to right */
    public static <E> Comparator<Set<E>> setComparator(Comparator<E> cmp) {
        return (s1, s2) -> {
            int sizeCmp = Integer.compare(s1.size(), s2.size());
            if (sizeCmp != 0) return sizeCmp;

            List<E> a = new ArrayList<>(s1);
            List<E> b = new ArrayList<>(s2);
            a.sort(cmp);
            b.sort(cmp);

            for (int i = 0; i < a.size(); i++) {
                int c = cmp.compare(a.get(i), b.get(i));
                if (c != 0) return c;
            }
            return 0;
        };
    }

    private static Set<String> fill(Set<String> set, String... items) {
        for (String s : items) set.add(s);
        return set;
    }

    public static void main(String[] args) {
        Set<String> mine = fill(new MySet<>(), "OOP", "course", "so", "EZ");
        Set<String> hash = fill(new HashSet<>(), "EZ", "so", "course", "OOP");
        Set<String> tree = fill(new TreeSet<>(), "so", "OOP", "EZ", "course");

        // interoperability: should all be true
        System.out.println(mine.equals(hash) && hash.equals(mine));
        System.out.println(mine.equals(tree) && tree.equals(mine));
        System.out.println(mine.hashCode() == hash.hashCode()
                && mine.hashCode() == tree.hashCode());

        // toArray
        System.out.println(Arrays.toString(mine.toArray(new String[0])));

        Comparator<Set<String>> shortlex = setComparator(new ShortlexComparator());
        Comparator<Set<String>> natural = setComparator(Comparator.<String>naturalOrder());

        // same elements: should be 0
        System.out.println(shortlex.compare(mine, hash));

        List<Set<String>> sets = new ArrayList<>();
        sets.add(mine);
        sets.add(fill(new MySet<>(), "a", "bb"));
        sets.add(fill(new HashSet<>(), "Z", "ccc"));
        sets.add(fill(new MySet<>(), "zzz"));
        sets.add(new MySet<>());

        Collections.sort(sets, shortlex);
        System.out.println("shortlex: " + sets);

        Collections.sort(sets, natural);
        System.out.println("natural:  " + sets);

        Collections.sort(sets, shortlex.reversed());
        System.out.println("reversed: " + sets);
    }
}
