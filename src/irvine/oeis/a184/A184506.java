package irvine.oeis.a184;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A184506 G.f.: A(x) = 1 + x*G(x)/F(x) where F(x) = A(x/F(x)) and G(x) = A(x*G(x)).
 * @author Gregory Morse
 */
public class A184506 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  private final boolean mQuotient;

  protected A184506(final boolean quotient) {
    mQuotient = quotient;
  }

  /** Construct the sequence. */
  public A184506() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.reversion(RING.divide(RING.x(), f));
      final Series<Z> h = RING.shift(RING.reversion(RING.shift(f, 1)), -1);
      final Z c = (mQuotient ? RING.divide(g, h) : RING.multiply(g, h)).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
