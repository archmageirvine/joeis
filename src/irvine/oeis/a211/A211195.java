package irvine.oeis.a211;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A211195 a(n) = 2*Sum_{k=0..n-1} {[x^k] A(x)^(n-k)} * {[x^(n-k-1)] A(x)^(k+1)/(k+1)} for n&gt;0, with a(0)=1, where g.f. A(x) = Sum_{n&gt;=0} a(n)*x^n.
 * @author Gregory Morse
 */
public class A211195 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Q sum = Q.ZERO;
      for (int k = 0; k < mN; ++k) {
        final Z u = RING.pow(f, mN - k).coeff(k);
        final Z v = RING.pow(f, k + 1).coeff(mN - k - 1);
        sum = sum.add(new Q(u.multiply(v), k + 1));
      }
      final Z c = sum.multiply(2).toZ();
      mA.add(c);
    }
    return mA.get(mN);
  }
}
