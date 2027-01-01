package irvine.oeis.a217;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A217567 E.g.f. satisfies: A(x) = ( Sum_{n&gt;=0} x^n/n!^2 )^A(x) where A(x) = Sum_{n&gt;=0} a(n)*x^n/n!^2.
 * @author Gregory Morse
 */
public class A217567 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      final List<Q> b = new ArrayList<>();
      for (int k = 0; k <= mN; ++k) {
        b.add(new Q(1, Functions.FACTORIAL.z(k).square()));
      }
      final Q c = RING.pow(RING.create(b), f).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN).square()).toZ();
  }
}
