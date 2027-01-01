package irvine.oeis.a176;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A176720 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} 2*x^(n^2)*A(x)^n.
 * @author Gregory Morse
 */
public class A176720 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Z c = Z.ZERO;
      for (int k = 1; k <= mN / k; ++k) {
        c = c.add(RING.pow(f, k).coeff(mN - k * k).multiply2());
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
