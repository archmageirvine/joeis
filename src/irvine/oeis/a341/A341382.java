package irvine.oeis.a341;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A341382 G.f. A(x) satisfies: A(x) = P(x)/Q(x) where P(x) = Sum_{n&gt;=0} (n+1)*x^n*A(x)^n/(1 - x*A(x)^(n+1)) and Q(x) = Sum_{n&gt;=0} x^n*A(x)^n/(1 - x*A(x)^(n+1)).
 * @author Gregory Morse
 */
public class A341382 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A341382() {
    super(false, (n, j, a) -> SQ.multiply(SQ.pow(a, n + (n + 1) * j), SQ.subtract(SQ.monomial(new Q(n + 1), 0), a)));
  }
}
