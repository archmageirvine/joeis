package irvine.oeis.a055;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A055534 Number of labeled order relations on n nodes in which longest chain has n-2 nodes.
 * @author Gregory Morse
 */
public class A055534 extends AbstractSequence {

  private int mN = 2;

  /** Construct the sequence. */
  public A055534() {
    super(3);
  }

  @Override
  public Z next() {
    final int m = ++mN - 2;
    // Mark a longest chain. The two remaining points are incomparable
    // with the nonempty intervals [a,b) and [c,d) of this chain.
    Z sum = Z.ZERO;
    for (int a = 0; a < m; ++a) {
      for (int b = a + 1; b <= m; ++b) {
        for (int c = 0; c < m; ++c) {
          for (int d = c + 1; d <= m; ++d) {
            // Weight by the reciprocal number of longest chains, scaled by 12.
            final int chains = 1 + (b == a + 1 ? 1 : 0) + (d == c + 1 ? 1 : 0);
            if (b >= c && d >= a) {
              sum = sum.add(12 / chains);
            }
            // First extra point below the second, or symmetrically vice versa.
            // Disjoint intervals leave the intervening chain points intact.
            final int skipped = d - a - Math.max(0, c - b);
            if (a <= c && b <= d && skipped >= 2) {
              sum = sum.add(24 / (chains + (skipped == 2 ? 1 : 0)));
            }
          }
        }
      }
    }
    return Functions.FACTORIAL.z(mN).multiply(sum).divide(24);
  }
}
