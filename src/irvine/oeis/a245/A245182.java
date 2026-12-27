package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a008.A008284;

/**
 * A245182 Irregular triangle read by rows: T(n,k) (n&gt;=2, 1&lt;=k&lt;=n) gives number of arrangements of the elements from the multiset M(n, 2) into exactly k disjoint cycles.
 * @author Gregory Morse
 */
public class A245182 extends AbstractSequence {

  private final int mCopies;
  private final A008284 mPartitions = new A008284();
  private int mN;
  private int mK = 0;

  /** Construct the sequence. */
  public A245182() {
    this(2);
  }

  /**
   * Choose the number of copies of the repeated symbol.
   * @param copies number of copies
   */
  protected A245182(final int copies) {
    super(copies);
    mCopies = copies;
    mN = copies;
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    final int distinct = mN - mCopies;
    if (distinct == 0) {
      return mPartitions.a(mCopies, mK);
    }
    Z result = Z.ZERO;
    for (int m = 1; m <= Math.min(distinct, mK); ++m) {
      final int k = mK - m;
      if (k == 0) {
        result = result.add(Functions.STIRLING1.z(distinct, m).abs()
          .multiply(Binomial.binomial(distinct + (long) mCopies - 1, mCopies)));
      } else {
        Z sum = Z.ZERO;
        for (int j = 0; j <= mCopies - k; ++j) {
          sum = sum.add(Binomial.binomial(distinct + (long) j - 1, j).multiply(mPartitions.a(mCopies - j, k)));
        }
        result = result.add(Functions.STIRLING1.z(distinct, m).abs().multiply(sum));
      }
    }
    return result;
  }
}
