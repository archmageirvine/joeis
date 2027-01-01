package irvine.oeis.a132;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A132332 G.f.: A(x) = A_1 where A_1 = 1/[1 - x*(A_2)^2], A_2 = 1/[1 - x^2*(A_3)^2], A_3 = 1/[1 - x^3*(A_4)^2], ... A_n = 1/[1 - x^n*(A_{n+1})^2] for n&gt;=1.
 * @author Gregory Morse
 */
public class A132332 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final int mPower;
  private final int mOuter;
  private int mN = -1;

  protected A132332(final int power, final int outer) {
    mPower = power;
    mOuter = outer;
  }

  /** Construct the sequence. */
  public A132332() {
    this(2, 1);
  }

  @Override
  public Z next() {
    Series<Z> f = RING.one();
    for (int k = ++mN; k >= 1; --k) {
      f = RING.inverse(RING.subtract(RING.one(), RING.shift(RING.pow(f, mPower), k)));
    }
    return RING.pow(f, mOuter).coeff(mN);
  }
}
