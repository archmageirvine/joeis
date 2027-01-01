package irvine.oeis.a185;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A185898 G.f. satisfies: x + x^2 = A(x - A(x)^2).
 * @author Gregory Morse
 */
public class A185898 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> g = RING.reversion(RING.subtract(RING.x(), RING.square(f)));
      final Z c = g.coeff(mN).add(RING.square(g).coeff(mN));
      mA.add(c);
    }
    return mA.get(mN);
  }
}
