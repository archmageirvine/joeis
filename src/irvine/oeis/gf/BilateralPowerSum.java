package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Solve a bilateral sum of shifted powers of <code>x^j - 2 A(x)</code>
 * with optional sign alternation on the second term.
 * @author Gregory Morse
 */
public class BilateralPowerSum extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mCoeffs = new ArrayList<>();
  private final Series<Z> mA = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return mCoeffs.get((int) n);
    }
  };
  private final List<Series<Z>> mTerms = new ArrayList<>();
  private final int mK;
  private final boolean mAlternating;
  private int mN = -1;
  private int mPositive = 1;
  private int mNegative = 1;

  /**
   * Construct the sequence.
   * @param k linear weight, or zero for triangular exponents
   * @param alternating alternate the sign of the series
   */
  public BilateralPowerSum(final int k, final boolean alternating) {
    mK = k;
    mAlternating = alternating;
    mCoeffs.add(Z.ONE);
  }

  private long shift(final long j) {
    return mK == 0 ? j * (j + 1) / 2 : mK * j;
  }

  private long exponent(final long j) {
    return mK == 0 ? j + 1 : (mK + 1) * j + 1;
  }

  private Series<Z> twice(final int j) {
    return RING.multiply(mA, mAlternating && (j & 1) != 0 ? Z.TWO.negate() : Z.TWO);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (shift(mPositive) == mN) {
      final int j = mPositive++;
      mTerms.add(RING.shift(RING.pow(RING.subtract(RING.monomial(j), twice(j)), exponent(j)), mN));
    }
    // For index -j factor x^(-j) out of the base before taking the power.
    while (shift(-mNegative) - mNegative * exponent(-mNegative) <= mN) {
      final int j = mNegative++;
      final Series<Z> base = RING.subtract(RING.one(), RING.shift(twice(j), j));
      mTerms.add(RING.shift(RING.pow(base, exponent(-j)), shift(-j) - j * exponent(-j)));
    }
    Z sum = Z.ZERO;
    for (final Series<Z> term : mTerms) {
      sum = sum.add(term.coeff(mN));
    }
    final Z res = sum.divide2();
    mCoeffs.add(res);
    return res;
  }
}
