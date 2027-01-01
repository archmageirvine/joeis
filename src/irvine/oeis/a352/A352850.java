package irvine.oeis.a352;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A352850 E.g.f. A(x) satisfies: [x^k] A(x)^n = 0 for k = n*(n-1)/2 + 1 through n*(n+1)/2, for n &gt; 1.
 * @author Gregory Morse
 */
public class A352850 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE, Q.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      int k = 2;
      while ((long) k * (k + 1) / 2 < mN) {
        ++k;
      }
      final Q c = RING.pow(f, k).coeff(mN).divide(-k);
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
