package irvine.oeis.a137;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A137983 G.f.: A(x) = 1/(1 - x*A_0(x)) where A_0(x) = 1/(1 - 2x*A_1(x)^(1/2)) such that A_{n-1}(x) = 1/(1 - 2^n*x*[A_{n}(x)]^(1/2^n)) for n&gt;=1 with A_0(x) equal to the g.f. of A137984.
 * @author Gregory Morse
 */
public class A137983 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final int mStart;
  private int mN = -1;

  protected A137983(final int start) {
    mStart = start;
  }

  /** Construct the sequence. */
  public A137983() {
    this(0);
  }

  @Override
  public Z next() {
    ++mN;
    Series<Q> f = RING.one();
    for (int k = mN + mStart - 1; k >= mStart; --k) {
      final Z d = Z.ONE.shiftLeft(k);
      final Series<Q> g = RING.multiply(RING.powE(f, new Q(1, d)), new Q(d));
      f = RING.inverse(RING.subtract(RING.one(), RING.shift(g, 1)));
    }
    return f.coeff(mN).toZ();
  }
}
