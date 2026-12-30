package irvine.oeis.a283;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A283613 T(n,k) = number of linear arrays of n 1's, n -1's, and k 0's such that no two adjacent elements are equal.
 * @author Gregory Morse
 */
public class A283613 extends Sequence0 {

  private final boolean mCircular;
  private int mN = 0;
  private int mK = -1;

  /**
   * Construct the sequence.
   * @param circular whether the ends are adjacent
   */
  protected A283613(final boolean circular) {
    mCircular = circular;
  }

  /** Construct the sequence. */
  public A283613() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mK > 2 * mN + (mCircular ? 0 : 1)) {
      ++mN;
      mK = 0;
    }
    if (mN == 0) {
      return Z.ONE;
    }
    // Delete the zeros and count runs of equal signs. Each gap within a
    // run requires a zero; the remaining gaps can contain at most one.
    Z sum = Z.ZERO;
    for (int r = 2; r <= 2 * mN; r += mCircular ? 2 : 1) {
      final Z runs = Binomial.binomial(mN - 1, (r - 1) / 2).multiply(Binomial.binomial(mN - 1, r / 2 - 1));
      if (mCircular) {
        // Mark a positive run, choose its start, then remove the mark.
        sum = sum.add(runs.multiply(Binomial.binomial(r, 2 * mN - mK)).multiply(2L * mN + mK).divide(r / 2));
      } else {
        sum = sum.add(runs.multiply(Binomial.binomial(r + 1, 2 * mN + 1 - mK)).multiply2());
      }
    }
    return sum;
  }
}
