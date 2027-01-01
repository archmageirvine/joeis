package irvine.oeis.a341;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A341381 E.g.f. A(x) satisfies: A(x) = 1 + Integral Sum_{n&gt;=0} (x^n/n!) * A(x)^(2^n) dx.
 * @author Gregory Morse
 */
public class A341381 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      Q c = Q.ZERO;
      for (int k = 0; k < mN; ++k) {
        c = c.add(RING.pow(f, Z.ONE.shiftLeft(k)).coeff(mN - k - 1).divide(Functions.FACTORIAL.z(k)));
      }
      c = c.divide(mN);
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
