package irvine.oeis.a136;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A136584 G.f. A(x) satisfies: 1+x = Sum_{n&gt;=0} C(2^n,n) * x^n / A(x)^(2^n).
 * @author Gregory Morse
 */
public class A136584 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> inv = RING.inverse(f);
      Z c = inv.coeff(mN).subtract(mN == 1 ? 1 : 0);
      for (int k = 1; k <= mN; ++k) {
        final Z power = Z.ONE.shiftLeft(k);
        c = c.add(Binomial.binomial(power, k).multiply(RING.pow(inv, power).coeff(mN - k)));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
