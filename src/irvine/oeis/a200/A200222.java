package irvine.oeis.a200;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A200222 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} (x*A(x))^(n^2) * (A(x)^n + 1/A(x)^n).
 * @author Gregory Morse
 */
public class A200222 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A200222() {
    super(1, false, k -> new Q(k).pow(exact(new Q(2)).longValueExact()), (k, a) -> SQ.multiply(SQ.powE(a, new
      Q(k).pow(exact(new Q(2)).longValueExact())), SQ.add(SQ.powE(a, new Q(k)), SQ.divide(SQ.monomial(new Q(1),
      0), SQ.powE(a, new Q(k))))));
  }
}
