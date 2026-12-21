package irvine.oeis.a341;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A341320 G.f. A(x) satisfies: A(x) = P(x)/Q(x) where P(x) = Sum_{n&gt;=0} (n+1)*x^n*A(x)^(3*n)/(1 - x*A(x)^(n+1))^2 and Q(x) = Sum_{n&gt;=0} (n+1)*x^n*A(x)^(2*n)/(1 - x*A(x)^(n+2)).
 * @author Gregory Morse
 */
public class A341320 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A341320() {
    super(false, (n, j, a) -> SQ.multiply(SQ.subtract(
      SQ.multiply(SQ.pow(a, 3 * n + (n + 1) * j), new Q(j + 1)), SQ.pow(a, 2 * n + (n + 2) * j + 1)), new Q(n + 1)));
  }
}
