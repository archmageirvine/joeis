package irvine.oeis.a301;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A301434 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} ((1+x)^n - 1)^n * A(x)^n.
 * @author Gregory Morse
 */
public class A301434 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Z c = Z.ZERO;
      for (int k = 1; k <= mN; ++k) {
        final Series<Z> g = RING.subtract(RING.pow(RING.onePlusXToTheN(1), k), RING.one());
        c = c.add(RING.pow(RING.multiply(f, g), k).coeff(mN));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
