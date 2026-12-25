package irvine.oeis;

import irvine.math.z.Z;

/**
 * Diagonals of the type A q-derangement polynomials.
 * @author Gregory Morse
 */
public class QDerangementDiagonal extends Sequence1 {

  private final int mShift;
  private Z[] mCoefficients = {Z.ONE};
  private int mN = 0;
  private int mSize = 0;
  private int mLimit = 1;

  /**
   * Select the coefficient of q^n in the polynomial for n + shift.
   * @param shift difference between size and coefficient index
   */
  protected QDerangementDiagonal(final int shift) {
    mShift = shift;
  }

  private void advance() {
    final int size = ++mSize;
    final long degree = size * (size - 1L) / 2;
    final Z[] next = new Z[(int) Math.min(degree, mLimit) + 1];
    Z total = Z.ZERO;
    for (int k = 0; k < next.length; ++k) {
      if (k < mCoefficients.length) {
        total = total.add(mCoefficients[k]);
      }
      if (k >= size && k - size < mCoefficients.length) {
        total = total.subtract(mCoefficients[k - size]);
      }
      next[k] = total;
    }
    if (degree <= mLimit) {
      next[(int) degree] = next[(int) degree].add(Z.NEG_ONE.pow(size));
    }
    mCoefficients = next;
  }

  @Override
  public Z next() {
    if (++mN > mLimit) {
      mLimit = Math.multiplyExact(mLimit, 2);
      mSize = 0;
      mCoefficients = new Z[] {Z.ONE};
    }
    while (mSize < mN + mShift) {
      advance();
    }
    return mCoefficients[mN];
  }
}
