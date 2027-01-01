package irvine.oeis.a194;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A194937 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^n/sf(n) where A(x) = Sum_{n&gt;=0} a(n)*x^n/sf(n), and sf(n) = Product_{k=0..n} k! is the superfactorial of n (A000178).
 * @author Gregory Morse
 */
public class A194937 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE));
  private int mN = -1;
  private Z mScale = Z.ONE;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      Q c = Q.ZERO;
      Z d = Z.ONE;
      for (int k = 1; k <= mN; ++k) {
        d = d.multiply(Functions.FACTORIAL.z(k));
        c = c.add(RING.pow(f, k).coeff(mN - k).divide(d));
      }
      mScale = d;
      mA.add(c);
    }
    return mA.get(mN).multiply(mScale).toZ();
  }
}
