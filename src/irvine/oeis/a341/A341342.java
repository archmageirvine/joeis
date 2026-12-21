package irvine.oeis.a341;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A341342 G.f. A(x) satisfies: A(x) = P(x)/Q(x) where P(x) = Sum_{n&gt;=0} (n+1)*x^n/(1 - x*A(x)^n) and Q(x) = Sum_{n&gt;=0} x^n/(1 - x*A(x)^n).
 * @author Gregory Morse
 */
public class A341342 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A341342() {
    super(false, (n, j, a) -> SQ.multiply(SQ.pow(a, n * j), SQ.subtract(SQ.monomial(new Q(n + 1), 0), a)));
  }
}
