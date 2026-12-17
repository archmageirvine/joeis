package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Implicit bilateral sums of binomial powers.
 * @author Gregory Morse
 */
public class BilateralBinomialSeries extends AbstractSequence {

  private final List<Z> mB = new ArrayList<>();
  private final List<Z> mR = new ArrayList<>();
  private final List<Series<Z>> mPowers = new ArrayList<>();
  private final int mScale;
  private final int mSlope;
  private final int mShift;
  private final int mStride;
  private final int mSign;
  private final int mInitial;
  private final int mTheta;
  private final boolean mAlternatingSquares;
  private final boolean mAlternating;

  /**
   * Solve a bilateral sum of (x^k + c A)^k, with A(0) = 0.
   * @param scale c
   * @param alternating weight summand k by (-1)^k
   * @param theta multiplier of the square series on the right
   * @param alternatingSquares negate the odd square terms
   */
  protected BilateralBinomialSeries(final int scale, final boolean alternating, final int theta, final boolean alternatingSquares) {
    this(scale, 1, 0, 1, 1, 0, theta, alternating, alternatingSquares);
  }

  /**
   * Solve a bilateral sum of x^k (c A + e x^k)^(r k - 1).
   * @param scale c
   * @param slope r
   * @param sign e at k = 0
   * @param alternating negate e for odd k
   * @param initial constant coefficient of A
   * @param theta use theta_4 instead of a constant on the right
   */
  protected BilateralBinomialSeries(final int scale, final int slope, final int sign, final boolean alternating, final int initial, final boolean theta) {
    this(scale, slope, -1, 1, sign, initial, theta ? 2 : 0, alternating, theta);
  }

  /**
   * Solve a bilateral sum of (-1)^k x^(h k) (c A + x^(d k - h))^(k + 1).
   * @param scale c
   * @param stride d
   * @param shift h
   */
  protected BilateralBinomialSeries(final int scale, final int stride, final int shift) {
    this(scale, 1, shift, stride, 1, 1, 0, true, false);
  }

  /**
   * Solve a bilateral sum of x^k (c A + x^(d k))^(r k + 1).
   * @param scale c
   * @param stride d
   * @param slope r
   * @param alternating weight summand k by (-1)^k
   */
  protected BilateralBinomialSeries(final int scale, final int stride, final int slope, final boolean alternating) {
    this(scale, slope, 1, stride, 1, 1, 0, alternating, false);
  }

  private BilateralBinomialSeries(final int scale, final int slope, final int shift, final int stride,
                                  final int sign, final int initial, final int theta, final boolean alternating, final boolean alternatingSquares) {
    super(shift == 0 ? 1 : 0);
    mScale = scale;
    mSlope = slope;
    mShift = shift;
    mStride = stride;
    mSign = sign;
    mInitial = initial;
    mTheta = theta;
    mAlternatingSquares = alternatingSquares;
    mAlternating = alternating;
    mPowers.add(SeriesRing.SZ.one());
    mPowers.add(new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return n < 0 ? Z.ZERO : mB.get(Math.toIntExact(n));
      }
    });
    mR.add(Z.ZERO);
    if (shift == 0) {
      mB.add(Z.ZERO);
    }
  }

  private Z power(final int exponent, final long degree) {
    while (mPowers.size() <= exponent) {
      mPowers.add(SeriesRing.SZ.multiply(mPowers.get(mPowers.size() - 1), mPowers.get(1)));
    }
    return mPowers.get(exponent).coeff(degree);
  }

  // Put B = c A. Expand at k and -k, factoring the Laurent monomial
  // out of the negative power before using the binomial theorem.
  private Z residual(final int n) {
    final int h = mSlope > 1 ? 0 : Math.max(0, mShift);
    final int p = Integer.signum(mShift);
    final int outer = p == 0 ? 0 : Math.max(1, h);
    Z sum = Z.ZERO;
    // The term at -2 can start in degree one even when k = 2 exceeds n.
    for (int k = 1; k <= Math.max(2, n); ++k) {
      final boolean odd = mAlternating && (k & 1) != 0;
      final int e = odd && p < 0 ? -mSign : mSign;
      final int weight = odd && p >= 0 ? -1 : 1;
      final int r = mSlope * k + p;
      Z bin = Z.valueOf(weight);
      for (int j = 0; j <= r; ++j) {
        final long d = n - (long) outer * k - ((long) mStride * k - h) * j;
        if (d < 0 && mStride * k >= h) {
          break;
        }
        // When p = 0 the j = 0 terms are summed geometrically instead.
        if (d >= 0 && (p != 0 || (j != 0 && d >= r - j))) {
          sum = sum.add(power(r - j, d).multiply(bin));
        }
        bin = bin.multiply((long) e * (r - j)).divide(j + 1);
      }
      final int q = mSlope * k - p;
      final long step = (long) mStride * k + h;
      final long start = n + (long) outer * k - step * q;
      bin = Z.valueOf((q & 1) == 0 ? weight : e * weight);
      for (int i = 0; start - step * i >= 0 && !bin.isZero(); ++i) {
        final long degree = start - step * i;
        sum = sum.add(power(i, degree).multiply(bin));
        bin = bin.multiply((long) -e * (q + i)).divide(i + 1);
      }
    }
    final int root = (int) Math.sqrt(n);
    return root * root == n ? sum.subtract(mAlternatingSquares && (root & 1) != 0 ? -mTheta : mTheta) : sum;
  }

  @Override
  public Z next() {
    final int n = mB.size();
    if (n == 0) {
      mB.add(Z.valueOf((long) mScale * mInitial));
      return Z.valueOf(mInitial);
    }
    final Z r = residual(n);
    mR.add(r);
    Z b = r.negate();
    if (mShift <= 0) {
      Z product = Z.ZERO;
      for (int j = 1; j < n; ++j) {
        product = product.add(mR.get(j).multiply(mB.get(n - j)));
      }
      if (mShift == 0) {
        // 1/(1-s B) + R = 1, s = +/-1.
        b = product.add(mAlternating ? r : r.negate());
      } else {
        // 1/(B+e) + R = 1/q, q = B(0)+e.
        final long q = (long) mInitial * mScale + mSign;
        b = product.add(r.multiply(q)).multiply(q);
      }
    }
    mB.add(b);
    final Z[] qr = b.divideAndRemainder(Z.valueOf(mScale));
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral series coefficient");
    }
    return qr[0];
  }
}
