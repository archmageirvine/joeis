package irvine.oeis.cons;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Digits of an integer power minus one, using exact leading-digit intervals.
 * @author Gregory Morse
 */
public class PowerMinusOneDigits extends AbstractSequence {
  private final int mBase;
  private final int mExponent;
  private int mDigits = Integer.MAX_VALUE;
  private int mIndex = 0;
  private String mPrefix = "";

  /**
   * Constructs the decimal digits of <code>base^exponent - 1</code>.
   * @param offset sequence offset
   * @param base power base
   * @param exponent positive exponent
   */
  public PowerMinusOneDigits(final int offset, final int base, final int exponent) {
    super(offset);
    if (base < 2 || exponent < 1) {
      throw new IllegalArgumentException();
    }
    mBase = base;
    mExponent = exponent;
  }

  private static final class Interval {
    private final Z mLo;
    private final Z mHi;
    private final int mScale;

    private Interval(final Z lo, final Z hi, final int scale) {
      mLo = lo;
      mHi = hi;
      mScale = scale;
    }

    private Interval multiply(final Interval other, final int width) {
      final Z lo = mLo.multiply(other.mLo);
      final Z hi = mHi.multiply(other.mHi);
      final int scale = Math.addExact(mScale, other.mScale);
      final int cut = hi.toString().length() - width;
      if (cut <= 0) {
        return new Interval(lo, hi, scale);
      }
      final Z divisor = Z.TEN.pow(cut);
      return new Interval(lo.divide(divisor), hi.add(divisor).subtract(1).divide(divisor),
        Math.addExact(scale, cut));
    }
  }

  private Interval power(final int width) {
    final Z base = Z.valueOf(mBase);
    Interval step = new Interval(base, base, 0);
    Interval value = new Interval(Z.ONE, Z.ONE, 0);
    int exp = mExponent;
    while (exp > 0) {
      if ((exp & 1) != 0) {
        value = value.multiply(step, width);
      }
      exp >>>= 1;
      if (exp != 0) {
        step = step.multiply(step, width);
      }
    }
    return value;
  }

  private void update(final int wanted) {
    for (int guard = 24; ; guard = Math.multiplyExact(guard, 2)) {
      final Interval estimate = power(Math.addExact(wanted, guard));
      // floor((mantissa*10^scale - 1) / 10^scale) = mantissa - 1.
      // Both resulting strings therefore bound the leading digits exactly.
      final String lo = estimate.mLo.subtract(1).toString();
      final String hi = estimate.mHi.subtract(1).toString();
      if (estimate.mScale == 0) {
        mPrefix = lo;
        mDigits = lo.length();
        return;
      }
      if (lo.length() == hi.length() && wanted <= lo.length()
        && lo.regionMatches(0, hi, 0, wanted)) {
        mPrefix = lo.substring(0, wanted);
        mDigits = Math.addExact(lo.length(), estimate.mScale);
        return;
      }
    }
  }

  @Override
  public Z next() {
    if (mIndex >= mDigits) {
      return null;
    }
    if (mIndex >= mPrefix.length()) {
      update(Math.min(mDigits, Math.max(32, Math.multiplyExact(mIndex, 2))));
    }
    return Z.valueOf(mPrefix.charAt(mIndex++) - '0');
  }
}
