package irvine.oeis.recur;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Positive coefficients of sums of dilated Laurent trinomial powers.
 * @author Gregory Morse
 */
public class DivisorTrinomialLaurent extends Sequence1 {

  private final Z mCenter;
  private final Z mSquared;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param center constant coefficient of the trinomial
   */
  protected DivisorTrinomialLaurent(final int center) {
    mCenter = Z.valueOf(center);
    mSquared = mCenter.square();
  }

  private Z contribution(final long d) {
    final long r = d - mN / d;
    if (r < 0) {
      return Z.ZERO;
    }
    Z term = Binomial.binomial(d, r).multiply(mCenter.pow(r));
    Z sum = term;
    for (long j = 1, k = r; k >= 2; ++j, k -= 2) {
      term = term.multiply(k).multiply(k - 1).divide(mSquared.multiply(j).multiply(d - r + j));
      sum = sum.add(term);
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (long j = 1; j <= mN / j; ++j) {
      if (mN % j == 0) {
        sum = sum.add(contribution(mN / j));
      }
    }
    return sum;
  }
}
