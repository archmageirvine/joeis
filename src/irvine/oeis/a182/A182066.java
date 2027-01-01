package irvine.oeis.a182;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A182066 a(n) = sum of the squares of the coefficients of x^(2*k) in A(x^2)^{2*(n-2*k+1)}, as k varies from 0 to floor(n/2), with a(0)=1.
 * @author Gregory Morse
 */
public class A182066 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Z c = Z.ZERO;
      for (int k = 0; k <= mN / 2; ++k) {
        c = c.add(RING.pow(f, 2L * (mN - 2 * k + 1)).coeff(k).square());
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
