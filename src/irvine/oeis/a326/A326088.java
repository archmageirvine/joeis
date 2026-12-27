package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A326088 G.f. A(x) satisfies:  Sum_{n&gt;=0} A(x)^(n^2) * x^n  =  Sum_{n&gt;=0} ((1+x)^n - 1)^n.
 * @author Gregory Morse
 */
public class A326088 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A326088() {
    super((k, s) -> {
      final Series<Z> t = RING.subtract(RING.pow(RING.onePlusXToTheN(1), k + 1), RING.one());
      return RING.subtract(RING.pow(RING.shift(t, -1), k + 1), RING.pow(s, (k + 1) * (k + 1)));
    });
  }
}
