package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.PartialProductSeries;

/**
 * A206140 G.f.: Sum_{n&gt;=0} x^n/Product_{k=1..n} (1 - Lucas(k)*x^k + (-1)^k*x^(2*k)).
 * @author Gregory Morse
 */
public class A206140 extends PartialProductSeries {

  @Override
  protected Series<Z> factor(final int k) {
    final Series<Z> t = RING.oneMinusXToTheN(Functions.LUCAS.z(k), k);
    return RING.inverse(RING.add(t, RING.monomial((k & 1) == 0 ? Z.ONE : Z.NEG_ONE, 2L * k)));
  }
}
