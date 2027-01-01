package irvine.oeis.a306;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A306763 G.f. A(x) satisfies: Sum_{n&gt;=0} A(x)^(n^2) * x^n = Sum_{n&gt;=0} binomial(n^2,n) * x^n.
 * @author Gregory Morse
 */
public class A306763 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final long r = mN + 1L;
      Z c = Functions.BINOMIAL.z(r * r, r);
      for (long k = 2; k <= r; ++k) {
        c = c.subtract(RING.pow(f, k * k).coeff(r - k));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
