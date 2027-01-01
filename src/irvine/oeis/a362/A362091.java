package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A362091 Expansion of odd function A(x) = Sum_{n&gt;=1} a(n)*x^(2*n-1)/(2*n-1)! = x*Product_{odd primes p} (1 + (-x^2)^((p - 1)/2) / p).
 * @author Gregory Morse
 */
public class A362091 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private Series<Q> mA = RING.one();
  private int mN = 0;

  @Override
  public Z next() {
    final int d = 2 * ++mN - 1;
    if (Z.valueOf(d).isProbablePrime()) {
      mA = RING.multiply(mA, RING.onePlusXToTheN(new Q((d & 3) == 1 ? 1 : -1, d), d - 1));
    }
    return mA.coeff(d - 1).multiply(Functions.FACTORIAL.z(d)).toZ();
  }
}
