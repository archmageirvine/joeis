package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Solve a monic implicit partial or bilateral theta identity coefficient by coefficient.
 * @author Gregory Morse
 */
public class ImplicitPartialThetaSequence extends Sequence0 {

  /** Forms of the implicit identity. */
  protected enum Kind {
    /** A partial series with affine exponents. */
    PARTIAL,
    /** A signed partial series with triangular exponents. */
    PARTIAL_SIGNED,
    /** A bilateral series with square exponents and alternating argument. */
    SQUARE_ALTERNATING,
    /** A signed bilateral series with square exponents. */
    SQUARE_SIGNED,
    /** A bilateral series with reciprocal linear powers. */
    RECIPROCAL_PAIR
  }

  private final Kind mKind;
  private final int mSlope;
  private final List<Z> mCoefficients = new ArrayList<>();
  private final Map<Long, Series<Z>> mPowers = new HashMap<>();
  private final Series<Z> mSeries = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return mCoefficients.get(Math.toIntExact(n));
    }
  };

  /**
   * Construct the series.
   * @param kind identity to solve
   */
  protected ImplicitPartialThetaSequence(final Kind kind) {
    this(kind, 0);
  }

  /**
   * Construct the series with affine exponents.
   * @param kind identity to solve
   * @param slope slope of the affine exponent
   */
  protected ImplicitPartialThetaSequence(final Kind kind, final int slope) {
    mKind = kind;
    mSlope = slope;
  }

  private Z power(final int n, final long e) {
    if (n == 0) {
      return Z.ONE;
    }
    return mPowers.computeIfAbsent(e, p -> SeriesRing.SZ.pow(mSeries, p.longValue())).coeff(n);
  }

  private Z summand(final int n, final long k, final long t) {
    final Z low;
    final Z high;
    switch (mKind) {
      case PARTIAL:
        low = power(n, mSlope * k + 1);
        return (t & 1) == 0 ? low.negate() : low;
      case PARTIAL_SIGNED:
        low = power(n, t + k + 1);
        return (k & 1) == 0 ? low.negate() : low;
      case SQUARE_ALTERNATING:
        low = power(n, k * k).add(power(n, (k + 1) * (k + 1)));
        return (t & 1) == 0 ? low.negate() : low;
      case SQUARE_SIGNED:
        low = power(n, k * k);
        high = power(n, (k + 1) * (k + 1));
        return (k & 1) == 0 ? low.subtract(high) : high.subtract(low);
      case RECIPROCAL_PAIR:
        // Multiply the identity by A to isolate the linear term A at x^0.
        return power(n, -k).add(power(n, k + 1));
      default:
        throw new IllegalStateException();
    }
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    Z total = n == 0 || n == 1 && mKind == Kind.SQUARE_SIGNED ? Z.ONE : Z.ZERO;
    for (long k = 1, t = 1; t <= n; t += ++k) {
      total = total.add(summand(n - (int) t, k, t));
    }
    mCoefficients.add(total);
    return total;
  }
}
