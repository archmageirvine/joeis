
package irvine.oeis.a002;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002875 Number of partitions of {1..3n} that are invariant under a permutation consisting of n 3-cycles with k orbits of blocks, maximized over k.
 * @author Sean A. Irvine
 */
public class A002875 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private int mN = -1;

  /** Construct the sequence. */
  public A002875() {
    mRows.add(new Z[] {Z.ONE});
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[] row = new Z[mN + 1];
    Z max = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      Z sum = Z.ZERO;
      Z binomial = Z.ONE;
      Z pow3 = Z.ONE;
      for (int j = 1; j <= mN; ++j) {
        final Z factor = binomial.multiply(pow3.add(1));
        final Z[] prev = mRows.get(mN - j);
        if (k - 1 < prev.length) {
          sum = sum.add(factor.multiply(prev[k - 1]));
        }
        // Update binomial(mN-1, j)
        if (j < mN) {
          binomial = binomial.multiply(mN - j).divide(j);
          pow3 = pow3.multiply(3);
        }
      }
      row[k] = sum;
      if (sum.compareTo(max) > 0) {
        max = sum;
      }
    }
    row[0] = Z.ZERO;
    mRows.add(row);
    return max;
  }
}
