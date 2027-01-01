package irvine.oeis.a138;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A138294 G.f.: A(x) = 1 + x*A_1(x)^2; A_1(x) = (1+x) + x*A_2(x)^2; A_2(x) = (1+x)^2 + x*A_3(x)^2; ...; A_{n}(x) = (1+x)^n + x*A_{n+1}(x)^2 for n&gt;=0 with A(x) = A_0(x).
 * @author Gregory Morse
 */
public class A138294 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final int mStart;
  private int mN = -1;

  protected A138294(final int start) {
    mStart = start;
  }

  /** Construct the sequence. */
  public A138294() {
    this(0);
  }

  @Override
  public Z next() {
    Series<Z> f = RING.one();
    for (int k = ++mN + mStart; k >= mStart; --k) {
      f = RING.cache(RING.add(RING.pow(RING.onePlusXToTheN(1), k), RING.shift(RING.square(f), 1)));
    }
    return f.coeff(mN);
  }
}
