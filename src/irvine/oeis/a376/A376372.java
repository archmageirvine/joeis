package irvine.oeis.a376;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376372 Numbers that occur exactly twice in A036038, i.e., numbers m such that the multinomial coefficient (x_1 + ... + x_k)!/(x_1! * ... * x_k!) is equal to m for exactly 2 integer partitions (x_1, ..., x_k).
 * @author Gregory Morse
 */
public class A376372 extends Sequence1 {

  private long mLimit = 1;
  private final TreeMap<Long, List<int[]>> mRows = new TreeMap<>();

  // Choose parts in ascending order, multiplying by successive binomial factors.
  private static void collect(final TreeMap<Long, List<int[]>> rows, final long limit, final int n, final int min, final long product, final int[] parts, final int depth) {
    if (depth > 0 && (depth > 1 || min > 1) && product > limit / 2) {
      parts[depth] = n;
      rows.computeIfAbsent(product, k -> new ArrayList<>()).add(Arrays.copyOf(parts, depth + 1));
    }
    long c = product;
    for (int j = 1; j <= n / 2; ++j) {
      c = Math.multiplyExact(c, n - j + 1) / j;
      if (c > limit) {
        break;
      }
      if (j >= min) {
        parts[depth] = j;
        collect(rows, limit, n - j, j, c, parts, depth + 1);
      }
    }
  }

  // Exclude the ubiquitous (1, n-1); every other split gives at least C(n,2).
  static void fill(final TreeMap<Long, List<int[]>> rows, final long limit) {
    final int[] parts = new int[Long.SIZE];
    for (int n = 3; (long) n * (n - 1) / 2 <= limit; ++n) {
      collect(rows, limit, n, 1, 1, parts, 0);
    }
  }

  @Override
  public Z next() {
    while (true) {
      while (mRows.isEmpty()) {
        mLimit = Math.multiplyExact(mLimit, 2);
        fill(mRows, mLimit);
      }
      final Map.Entry<Long, List<int[]>> e = mRows.pollFirstEntry();
      if (e.getValue().size() == 1) {
        return Z.valueOf(e.getKey());
      }
    }
  }
}
