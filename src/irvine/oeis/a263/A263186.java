package irvine.oeis.a263;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A263186 G.f. A(x) satisfies: A( x - A(x)*B(x) ) = x such that B( x - x*A(x) ) = x, where B(x) is the g.f. of A263187.
 * @author Gregory Morse
 */
public class A263186 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.reversion(RING.subtract(RING.x(), RING.shift(f, 1)));
      final Z c = RING.reversion(RING.subtract(RING.x(), RING.multiply(f, g))).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
