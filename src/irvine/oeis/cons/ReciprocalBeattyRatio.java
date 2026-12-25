package irvine.oeis.cons;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Decimal digits of the reciprocal of an isolated positive Beatty-series zero.
 * @author Gregory Morse
 */
public class ReciprocalBeattyRatio extends Sequence1 {

  private static final Z ERROR = Z.valueOf(4);
  private final IntFunction<Z> mTerm;
  private final List<Z> mCoefficients = new ArrayList<>();
  private Z mLow = Z.THREE;
  private Z mHigh = Z.FIVE;
  private Z mDecimal = Z.ONE;
  private int mBits = 3;

  /**
   * Construct the sequence.
   * The alternating series with coefficients floor(k * slope), k starting at one,
   * must have a unique simple dominant zero between 3/8 and 5/8,
   * with positive sign on the left and negative on the right.
   * @param slope slope of the Beatty terms, strictly between one and two
   */
  protected ReciprocalBeattyRatio(final CR slope) {
    this(slope, CR.ZERO);
  }

  /**
   * Construct the sequence with an intercept in its coefficients.
   * @param slope slope of the Beatty terms
   * @param intercept add before taking the floor
   */
  protected ReciprocalBeattyRatio(final CR slope, final CR intercept) {
    mTerm = k -> exactFloor(slope.multiply(k).add(intercept));
  }

  /**
   * Construct the sequence for a rational slope.
   * @param numerator slope numerator
   * @param denominator slope denominator
   */
  protected ReciprocalBeattyRatio(final int numerator, final int denominator) {
    mTerm = k -> Z.valueOf(k).multiply(numerator).divide(denominator);
  }

  private static Z exactFloor(final CR r) {
    for (int p = 24; ; p = Math.addExact(p, 24)) {
      final Z approx = r.getApprox(-p);
      final Z low = approx.subtract(1).shiftRight(p);
      if (low.equals(approx.add(1).shiftRight(p))) {
        return low;
      }
    }
  }

  private int sign(final Z x, final int bits, final int precision) {
    final int terms = Math.multiplyExact(4, precision);
    while (mCoefficients.size() < terms) {
      final int k = mCoefficients.size() + 1;
      final Z a = mTerm.apply(k);
      mCoefficients.add((k & 1) == 1 ? a : a.negate());
    }
    Z value = Z.ZERO;
    for (int j = terms - 1; j >= 0; --j) {
      value = value.multiply(x).shiftRight(bits).add(mCoefficients.get(j).shiftLeft(precision));
    }
    // Horner rounding costs less than three units. For |x| <= 2/3 and
    // |c_j| <= 3*(j+1), the omitted tail costs less than one unit.
    return value.abs().compareTo(ERROR) <= 0 ? 0 : value.signum();
  }

  private void update(final Z mid, final int addedBits, final int sign) {
    mLow = sign > 0 ? mid : mLow.shiftLeft(addedBits);
    mHigh = sign < 0 ? mid : mHigh.shiftLeft(addedBits);
    mBits += addedBits;
  }

  private void refine() {
    final Z mid = mLow.add(mHigh);
    final int s = sign(mid, mBits + 1, mBits + 32);
    if (s != 0) {
      update(mid, 1, s);
    } else {
      // The midpoint might be exactly the zero. At least one quarter
      // point is nonzero and can be used to shrink the bracket.
      final Z width = mHigh.subtract(mLow);
      final Z left = mid.multiply2().subtract(width);
      final Z right = mid.multiply2().add(width);
      for (int p = mBits + 32; ; p = Math.addExact(p, 16)) {
        final int a = sign(left, mBits + 2, p);
        if (a != 0) {
          update(left, 2, a);
          break;
        }
        final int b = sign(right, mBits + 2, p);
        if (b != 0) {
          update(right, 2, b);
          break;
        }
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      final Z numerator = mDecimal.shiftLeft(mBits);
      final Z lower = numerator.divide(mHigh);
      if (lower.equals(numerator.divide(mLow))) {
        mDecimal = mDecimal.multiply(10);
        return Z.valueOf(lower.mod(10));
      }
      refine();
    }
  }
}
