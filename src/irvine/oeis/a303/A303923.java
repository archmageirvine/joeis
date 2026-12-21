package irvine.oeis.a303;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A303923 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( 1 + x*A(x)^n - A(x) )^n.
 * @author Gregory Morse
 */
public class A303923 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mCoeffs = new ArrayList<>();
  private final Series<Z> mA = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return mCoeffs.get((int) n);
    }
  };
  private final List<Series<Z>> mTerms = new ArrayList<>();
  private final int mPower;
  private final boolean mOuter;
  private final Series<Z> mFirst;

  protected A303923(final int power, final boolean outer) {
    mPower = power;
    mOuter = outer;
    mCoeffs.add(Z.ONE);
    mFirst = RING.add(RING.one(), RING.shift(RING.pow(mA, power), 1));
  }

  /** Construct the sequence. */
  public A303923() {
    this(1, false);
  }

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Move the linear -A term to the left. For j >= 2 the base
    // starts at x (outer power) or x^2 (inner power).
    final int order = mOuter ? 1 : 2;
    if (mN >= 2 * order && mN % order == 0) {
      final int j = mN / order;
      final Series<Z> f = mOuter
        ? RING.pow(mFirst, j)
        : RING.add(RING.one(), RING.shift(RING.pow(mA, j + mPower - 1), 1));
      mTerms.add(RING.pow(RING.subtract(f, mA), j));
    }
    Z sum = mFirst.coeff(mN);
    for (final Series<Z> term : mTerms) {
      sum = sum.add(term.coeff(mN));
    }
    mCoeffs.add(sum);
    return sum;
  }
}
