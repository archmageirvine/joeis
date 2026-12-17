package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.DistinctShapeTableaux;

/**
 * A219272 Number A(n,k) of standard Young tableaux for partitions of n into distinct parts with largest part &lt;= k; triangle A(n,k), k&gt;=0, 0&lt;=n&lt;=k*(k+1)/2, read by columns.
 * @author Gregory Morse
 */
public class A219272 extends Sequence0 {

  private final boolean mExact;
  private final boolean mSum;
  private int mN = 0;
  private int mMax = -1;

  /**
   * Construct the sequence.
   * @param exact require the largest part to equal the bound
   * @param sum return column sums
   */
  protected A219272(final boolean exact, final boolean sum) {
    mExact = exact;
    mSum = sum;
  }

  /** Construct the sequence. */
  public A219272() {
    this(false, false);
  }

  static Z count(final int n, final int bound) {
    Z sum = Z.ZERO;
    for (int k = 0; k <= bound; ++k) {
      sum = sum.add(DistinctShapeTableaux.count(n, k, 1, bound));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mMax < 0 || mN > (long) mMax * (mMax + 1) / 2) {
      ++mMax;
      mN = mExact ? mMax : 0;
    }
    Z sum = Z.ZERO;
    do {
      sum = sum.add(count(mN, mMax));
      if (mExact && mMax > 0) {
        sum = sum.subtract(count(mN, mMax - 1));
      }
      ++mN;
    } while (mSum && mN <= (long) mMax * (mMax + 1) / 2);
    return sum;
  }
}
