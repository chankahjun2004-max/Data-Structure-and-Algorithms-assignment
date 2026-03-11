package utility;

public class FuzzySearchUtil {

    public static int score(String source, String keyword) {
        source = source.toLowerCase();
        keyword = keyword.toLowerCase();

        if (source.equals(keyword)) return 100;
        if (source.startsWith(keyword)) return 90;
        if (source.contains(keyword)) return 75;

        int distance = basicDistance(source, keyword);
        if (distance <= 2) return 60;
        if (distance <= 3) return 50;

        return 0;
    }

    private static int basicDistance(String a, String b) {
        int maxLen = Math.max(a.length(), b.length());
        int diff = 0;
        for (int i = 0; i < Math.min(a.length(), b.length()); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                diff++;
            }
        }
        diff += Math.abs(a.length() - b.length());
        return diff;
    }
}
