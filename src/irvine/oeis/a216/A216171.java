package irvine.oeis.a216;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A216171 G.f. A(x) satisfies: A( x - A(x)^3 ) = x+x^3 - A(x)^3.
 * @author Gregory Morse
 */
public class A216171 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE, Z.ZERO));
  private int mN = -1;

  @Override
  public Z next() {
    mN += 2;
    if (mN >= 3) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.reversion(RING.subtract(RING.x(), RING.pow(f, 3)));
      final Z c = RING.pow(g, 3).coeff(mN);
      mA.add(c);
      mA.add(Z.ZERO);
    }
    return mA.get(mN);
  }
}
