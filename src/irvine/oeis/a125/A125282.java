package irvine.oeis.a125;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A125282 G.f. satisfies: A(x) = Sum{n&gt;=0} x^n * A(n*x).
 * @author Gregory Morse
 */
public class A125282 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A125282() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())));
  }
}
