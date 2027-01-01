package irvine.oeis.a136;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A136750 G.f.: A(x) = x/(1-x) o x/(1-x^2) o x/(1-x^3) o x/(1-x^4) o..., composition of functions x/(1-x^n) for n = ...,3,2,1.
 * @author Gregory Morse
 */
public class A136750 extends AbstractSequence {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final boolean mAscending;
  private final boolean mDyadic;
  private int mN = 0;

  protected A136750(final int offset, final boolean ascending, final boolean dyadic) {
    super(offset);
    mAscending = ascending;
    mDyadic = dyadic;
  }

  /** Construct the sequence. */
  public A136750() {
    this(0, false, false);
  }

  @Override
  public Z next() {
    Series<Z> f = RING.x();
    ++mN;
    final int limit = mDyadic ? Integer.SIZE - Integer.numberOfLeadingZeros(mN) : mN;
    for (int k = 1; k <= limit; ++k) {
      final int j = mAscending ? k : limit + 1 - k;
      f = RING.divide(f, RING.subtract(RING.one(), RING.pow(f, mDyadic ? 1L << (j - 1) : j)));
    }
    return f.coeff(mN);
  }
}
