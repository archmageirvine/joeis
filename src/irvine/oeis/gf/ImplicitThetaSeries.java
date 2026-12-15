package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients of an implicit bilateral theta series with constant term one.
 * @author Gregory Morse
 */
public class ImplicitThetaSeries extends AbstractSequence {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mCoefficients = new ArrayList<>();
  private final Series<Z> mA = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return n < 0 ? Z.ZERO : mCoefficients.get(Math.toIntExact(n));
    }
  };
  private final List<Series<Z>> mPositive = new ArrayList<>();
  private final List<Series<Z>> mNegative = new ArrayList<>();
  private final boolean mPentagonal;
  private final int mScale;
  private final int mShift;
  private final int mMultiplier;
  private final int mPower;

  /**
   * Solve <code>c x^d A^r = Sum_{k in Z} (-1)^k x^(s k(k+1)/2) A^k</code>.
   * @param scale s
   * @param multiplier c
   * @param shift d
   * @param power r
   */
  protected ImplicitThetaSeries(final int scale, final int multiplier, final int shift, final int power) {
    this(0, false, scale, multiplier, shift, power);
  }

  /**
   * Solve <code>c x^d = Sum_{k in Z} x^(k(3k+1)/2) (A^(3k) - A^(-3k-1))</code>.
   * For d = -1 take A = xB: shifting the two sums by opposite units
   * gives F(x,xB) = x^(-2) B^(-3) F(x,B), hence F(x,B) = c x B^3.
   * @param multiplier c
   * @param degree d
   */
  protected ImplicitThetaSeries(final int multiplier, final int degree) {
    this(degree == -1 ? 1 : 0, true, 1, multiplier, Math.abs(degree), degree == -1 ? 3 : 0);
  }

  private ImplicitThetaSeries(final int offset, final boolean pentagonal, final int scale,
                              final int multiplier, final int shift, final int power) {
    super(offset);
    mPentagonal = pentagonal;
    mScale = scale;
    mMultiplier = multiplier;
    mShift = shift;
    mPower = power;
    mPositive.add(RING.one());
    mPositive.add(mA);
    mNegative.add(RING.one());
  }

  private Series<Z> power(final int exponent) {
    while (mPositive.size() <= exponent) {
      mPositive.add(RING.multiply(mPositive.get(mPositive.size() - 1), mA));
    }
    while (mNegative.size() <= -exponent) {
      mNegative.add(mNegative.size() == 1 ? RING.inverse(mA)
        : RING.multiply(mNegative.get(mNegative.size() - 1), mNegative.get(1)));
    }
    return exponent < 0 ? mNegative.get(-exponent) : mPositive.get(exponent);
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    Z sum = n == 0 ? Z.ONE : n < mShift ? Z.ZERO : power(mPower + 1).coeff(n - mShift).multiply(mMultiplier);
    // Multiply by A. The degree-zero pair gives A-1. For triangular
    // exponents pair k with -k-1. For pentagonal exponents the remaining
    // pairs have indices j = 2,3,5,6,... and degree j(j+1)/6.
    for (int k = 1; ; ++k) {
      final int j = mPentagonal ? k + (k + 1) / 2 : k;
      final long d = n - (long) mScale * j * (j + 1) / (mPentagonal ? 6 : 2);
      if (d < 0) {
        break;
      }
      final Z term = power(j + 1).coeff(d).subtract(power(-j).coeff(d));
      sum = (k & 1) == 1 ? sum.add(term) : sum.subtract(term);
    }
    mCoefficients.add(sum);
    return sum;
  }
}
