package irvine.oeis.a185;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A185751 a(n) equals the coefficient of x^(2n-1) in the n-th iteration of x/(1-x^2) for n&gt;=1.
 * @author Gregory Morse
 */
public class A185751 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final boolean mByDegree;
  private int mN = 0;

  protected A185751(final boolean byDegree) {
    mByDegree = byDegree;
  }

  /** Construct the sequence. */
  public A185751() {
    this(false);
  }

  @Override
  public Z next() {
    final int degree = 2 * ++mN - 1;
    final int iterations = mByDegree ? degree : mN;
    Series<Z> f = RING.x();
    for (int k = 0; k < iterations; ++k) {
      f = RING.cache(RING.divide(f, RING.subtract(RING.one(), RING.square(f))));
    }
    return f.coeff(degree);
  }
}
