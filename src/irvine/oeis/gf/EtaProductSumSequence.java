package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.transform.EtaProductSequence;

/**
 * An integer linear combination of shifted, normalized eta products, with an optional common divisor.
 * @author Gregory Morse
 */
public class EtaProductSumSequence extends AbstractSequence {

  private final int mDivisor;
  private final int[] mShifts;
  private final long[] mWeights;
  private final Sequence[] mProducts;
  private int mN;

  /**
   * Construct the series.
   * @param offset first sequence index
   * @param divisor common divisor
   * @param shifts first degree of each eta product
   * @param weights multiplier of each eta product
   * @param signatures signatures of the normalized eta products
   */
  protected EtaProductSumSequence(final int offset, final int divisor, final int[] shifts,
                                  final long[] weights, final String... signatures) {
    super(offset);
    mN = offset - 1;
    mDivisor = divisor;
    mShifts = shifts.clone();
    mWeights = weights.clone();
    mProducts = new Sequence[signatures.length];
    for (int k = 0; k < signatures.length; ++k) {
      mProducts[k] = new EtaProductSequence(0, signatures[k]).skip(Math.max(0, offset - mShifts[k]));
    }
  }

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int k = 0; k < mProducts.length; ++k) {
      if (mN >= mShifts[k]) {
        total = total.add(mProducts[k].next().multiply(mWeights[k]));
      }
    }
    if (mDivisor == 1) {
      return total;
    }
    final Z[] qr = total.divideAndRemainder(mDivisor);
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral series coefficient");
    }
    return qr[0];
  }
}
