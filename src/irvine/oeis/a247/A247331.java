package irvine.oeis.a247;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A247331 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (3 + A(x)^n)^n.
 * @author Gregory Morse
 */
public class A247331 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A247331() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.monomial(new Q(3), 0), SQ.powE(a, new Q(k))), exact(new
      Q(k)).longValueExact()));
  }
}
