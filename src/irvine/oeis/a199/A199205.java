package irvine.oeis.a199;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * A199205 Number of distinct values taken by 4th derivative of x^x^...^x (with n x's and parentheses inserted in all possible ways) at x=1.
 * @author Gregory Morse
 */
public class A199205 extends Sequence1 {

  private final Map<Long, Z> mSquares = new HashMap<>();
  private int mN = 0;

  private Z squareSums(final int m, final int s) {
    if (m == 0) {
      return s == 0 ? Z.ONE : Z.ZERO;
    }
    if (s == 0) {
      return Z.ONE;
    }
    final long key = ((long) m << 32) + s;
    final Z cached = mSquares.get(key);
    if (cached != null) {
      return cached;
    }
    Z result = Z.ZERO;
    for (int k = 0; k <= s; ++k) {
      result = result.or(squareSums(m - 1, s - k).shiftLeft(Math.multiplyExact(k, k)));
    }
    mSquares.put(key, result);
    return result;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final Set<Z> values = new HashSet<>();
    for (int m = 1; m < mN; ++m) {
      final Z root = Z.valueOf(m).multiply(m).multiply(4L * m + 6).subtract(2L * m);
      for (int s = 0; s <= mN - 1 - m; ++s) {
        final int remaining = mN - 1 - m - s;
        if (s == 0 && remaining > 0) {
          continue;
        }
        final Z base = root.add(Z.valueOf(24L * m - 12).multiply(s));
        Z squares = squareSums(m, s);
        while (!squares.isZero()) {
          final int q = squares.getLowestSetBit();
          squares = squares.clearBit(q);
          // m, s and t are the populations of levels 1, 2 and 3;
          // q is the sum of squared child counts at level 1.
          for (int t = remaining == 0 ? 0 : 1; t <= remaining; ++t) {
            values.add(base.add(12L * q + 24L * t));
          }
        }
      }
    }
    return Z.valueOf(values.size());
  }

  /** Construct the sequence. */
  public A199205() {
    super();
  }
}
