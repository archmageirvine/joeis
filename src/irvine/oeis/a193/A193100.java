package irvine.oeis.a193;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A193100 E.g.f. A(x) satisfies: A'(x) = x + A(A(x)), where A(x) = Sum_{n&gt;=0} a(n)*x^(3*n+2)/(3*n+2)!.
 * @author Gregory Morse
 */
public class A193100 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ZERO, Q.ZERO, new Q(1, 2)));
  private int mN = -1;

  @Override
  public Z next() {
    mN += 3;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      final Q c = RING.substitute(f, f).coeff(mN - 1).divide(mN);
      mA.add(Q.ZERO);
      mA.add(Q.ZERO);
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
