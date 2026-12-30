package irvine.oeis.a096;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A096793 Triangle read by rows: a(n,k) is the number of Dyck n-paths containing k odd-length ascents.
 * @author Gregory Morse
 */
public class A096793 extends Sequence0 {

  private final boolean mEven;
  private int mN = -1;
  private int mK = 0;

  /**
   * Construct the distribution.
   * @param even mark even instead of odd ascents
   */
  protected A096793(final boolean even) {
    mEven = even;
  }

  /** Construct the sequence. */
  public A096793() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mK > (mEven ? mN / 2 : mN)) {
      ++mN;
      mK = 0;
    }
    if (mN == 0) {
      return Z.ONE;
    }
    // Cycle lemma: choose the nonempty ascent slots, their parities and the extra pairs.
    Z sum = Z.ZERO;
    for (int j = Math.max(1, mK); j <= mN; ++j) {
      final int left = mN - (mEven ? j + mK : 2 * j - mK);
      if (left >= 0 && (left & 1) == 0) {
        sum = sum.add(Binomial.binomial(mN + 1, j).multiply(Binomial.binomial(j, mK)).multiply(Binomial.binomial(j - 1 + left / 2, j - 1)));
      }
    }
    return sum.divide(mN + 1);
  }
}
