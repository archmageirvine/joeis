package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A323345 Square array read by ascending antidiagonals: T(n, k) is the number of partitions of n where parts, if sorted in ascending order, form an arithmetic progression (AP) with common difference of k; n &gt;= 1, k &gt;= 0.
 * parts, if sorted in ascending order, form an arithmetic progression (AP) with common difference of k; n &gt;= 1, k &gt;= 0.
 * @author Gregory Morse
 */
public class A323345 extends LambdaArray {
  /** Construct the sequence. */
  public A323345() {
    super(1, 0, 0, 1, (n, k) -> Z.valueOf(count(n + 1L, k, false)));
  }

  /**
   * Count progressions of positive parts of a given total.
   * @param n total of the parts
   * @param difference consecutive difference
   * @param byLength whether to sum the lengths instead of counting the progressions
   * @return count or total length
   */
  public static long count(final long n, final long difference, final boolean byLength) {
    long count = 0;
    for (long k = 1, minimal = 1; minimal <= n; ++k, minimal += 1 + difference * (k - 1)) {
      if ((n - minimal) % k == 0) {
        count += byLength ? k : 1;
      }
    }
    return count;
  }
}
