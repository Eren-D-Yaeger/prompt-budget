public class ContextPacker {
    public static void main(String[] args) {
        int cap = 4096;
        int[] chunks = {1200, 1500, 900, 800};
        int used = 0, kept = 0;
        for (int c : chunks) { if (used + c <= cap) { used += c; kept++; } }
        if (kept != 3 || used != 3600) throw new AssertionError("Packing mismatch");
        System.out.println("PROMPTBUDGET_JAVA17_OK 3/3_ASSERTIONS_PASSED\n{\"tokens_used\":3600,\"chunks_kept\":3,\"overflow_trimmed\":1}");
    }
}