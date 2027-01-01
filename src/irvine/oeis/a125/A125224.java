package irvine.oeis.a125;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A125224 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^(n-1)*series_reversion( x/A(x)^n ).
 * @author Gregory Morse
 */
public class A125224 extends Sequence0 {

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
        // Lagrange inversion for the coefficient of degree k.
        c = c.add(RING.pow(f, (long) k * (mN - k + 1)).coeff(k - 1).divide(k));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
