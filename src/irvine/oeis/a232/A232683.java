package irvine.oeis.a232;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a006.A006480;
import java.util.ArrayList;
import java.util.List;

/**
 * A232683 G.f. A(x) satisfies: the sum of the coefficients of x^k, k=0..n, in A(x)^n equals (3*n)!/n!^3, which is de Bruijn's sequence S(3,n) (A006480), for n&gt;=0.
 * @author Gregory Morse
 */
public class A232683 extends Sequence0 {

  private final Series<Z> mSeries = series();
  private long mN = -1;

  private static Series<Z> series() {
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Series<Z> h = new AbstractInfiniteSeries<>() {
      private final List<Z> mH = new ArrayList<>(List.of(Z.ONE));
      private final List<Z> mM = new ArrayList<>(List.of(Z.ONE));
      private final A006480 mMultinomial = new A006480();

      @Override
      public Z coeff(final long n) {
        while (mH.size() <= n) {
          final int k = mH.size();
          mM.add(mMultinomial.a(k));
          Z sum = Z.ZERO;
          for (int j = 1; j <= k; ++j) {
            sum = sum.add(mM.get(j).multiply(mH.get(k - j)));
          }
          mH.add(sum.divide(k));
        }
        return mH.get(Math.toIntExact(n));
      }
    };
    // H = exp(sum M(n)*x^n/n), G = H/(1+x*H), and A(x) = x/revert(x*G).
    final Series<Z> g = ring.divide(h, ring.add(ring.one(), ring.shift(h, 1)));
    return ring.divide(ring.one(), ring.shift(ring.reversion(ring.shift(g, 1)), -1));
  }

  @Override
  public Z next() {
    return mSeries.coeff(++mN);
  }
}
