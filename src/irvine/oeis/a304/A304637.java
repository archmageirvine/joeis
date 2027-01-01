package irvine.oeis.a304;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A304637 G.f. A(x) satisfies: A(x) = 1 + x*Sum_{n&gt;=0} (A(x)^n - 1/A(x)^n)^n.
 * @author Gregory Morse
 */
public class A304637 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Z c = Z.ZERO;
      for (int k = 0; k < mN; ++k) {
        final Series<Z> g = RING.pow(f, k);
        c = c.add(RING.pow(RING.subtract(g, RING.inverse(g)), k).coeff(mN - 1));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
