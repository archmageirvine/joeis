package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A270295 Numbers that equal the sum of the squares of the digits of their own square in base 27.
 * @author Gregory Morse
 */
public class A270295 extends Sequence1 {
  private final int mBase;
  private final Z mBound;
  private Z mN = Z.NEG_ONE;

  /** Construct the sequence. */
  public A270295() {
    this(27);
  }

  /**
   * Choose the radix for the fixed-point equation.
   * @param base digit radix
   */
  protected A270295(final int base) {
    mBase = base;
    final Z maxDigitSquare = Z.valueOf(base - 1).square();
    int digits = 1;
    Z place = Z.ONE;
    // A d-digit n has n^2 < b^(2d). Once b^(d-1) exceeds the
    // resulting upper bound 2d(b-1)^2, it stays larger.
    while (place.compareTo(maxDigitSquare.multiply(2L * digits)) <= 0) {
      place = place.multiply(base);
      ++digits;
    }
    mBound = maxDigitSquare.multiply(2L * (digits - 1));
  }

  @Override
  public Z next() {
    while (mN.compareTo(mBound) < 0) {
      mN = mN.add(1);
      if (mN.equals(Functions.DIGIT_SUM_SQUARES.z(mBase, mN.square()))) {
        return mN;
      }
    }
    return null;
  }
}
