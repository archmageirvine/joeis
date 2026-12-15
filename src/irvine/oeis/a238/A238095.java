package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A238095 Array read by antidiagonals upwards: T(n,k) (n&gt;=1, k&gt;=0) = number of Dyck paths of semilength k avoiding the pattern U^(n-1) D^(n-1) U D.
 * @author Gregory Morse
 */
public class A238095 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A238095() {
    super(1, 1, 0, 1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final String pattern = "U".repeat(n - 1) + "D".repeat(n - 1) + "UD";
    // Track height and the longest prefix matched as a subsequence.
    Z[][] counts = new Z[k + 1][pattern.length()];
    counts[0][0] = Z.ONE;
    for (int step = 0; step < 2 * k; ++step) {
      final Z[][] next = new Z[k + 1][pattern.length()];
      for (int h = step & 1; h <= Math.min(step, 2 * k - step); h += 2) {
        for (int j = 0; j < pattern.length(); ++j) {
          if (counts[h][j] != null) {
            for (int d = -1; d <= 1; d += 2) {
              final int m = j + (pattern.charAt(j) == (d == 1 ? 'U' : 'D') ? 1 : 0);
              if (h + d >= 0 && h + d < 2 * k - step && m < pattern.length()) {
                final Z old = next[h + d][m];
                next[h + d][m] = old == null ? counts[h][j] : old.add(counts[h][j]);
              }
            }
          }
        }
      }
      counts = next;
    }
    Z sum = Z.ZERO;
    for (final Z v : counts[0]) {
      if (v != null) {
        sum = sum.add(v);
      }
    }
    return sum;
  }
}
