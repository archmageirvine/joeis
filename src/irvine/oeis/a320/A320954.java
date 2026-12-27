package irvine.oeis.a320;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A320954 G.f. A(x) satisfies: 1/(1-x) = Sum_{n&gt;=0} (1+x)^(n^2) * x^n / A(x)^n.
 * @author Gregory Morse
 */
public class A320954 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A320954() {
    super((k, s) -> {
      final Series<Z> t = RING.multiply(RING.pow(RING.onePlusXToTheN(1), (k + 1) * (k + 1)), RING.pow(s, -k));
      final Series<Z> u = RING.multiply(RING.oneMinusXToTheN(1), t);
      return k == 2 ? RING.subtract(u, RING.one()) : u;
    });
  }
}
