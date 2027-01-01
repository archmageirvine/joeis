package irvine.oeis.a185;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A185754 G.f. satisfies: A(x) = x + x*sqrt(A(A(x)) - A(x)).
 * @author Gregory Morse
 */
public class A185754 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE, Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 3) {
      final Series<Z> f = RING.create(mA);
      // The unknown coefficient occurs twice on the right of A = x + (x/rev(A)-1)^2.
      final Series<Z> g = RING.inverse(RING.shift(RING.reversion(f), -1));
      final Z c = RING.square(RING.subtract(g, RING.one())).coeff(mN).negate();
      mA.add(c);
    }
    return mA.get(mN);
  }
}
