package irvine.oeis.a341;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A341378 G.f. A(x) satisfies: A(x) = P(x)/Q(x) where P(x) = Sum_{n&gt;=0} (n+1)*x^n*(1 + x*A(x)^n)^n and Q(x) = Sum_{n&gt;=0} x^n*(1 + x*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A341378 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A341378() {
    super(false, (n, j, a) -> j > n ? SQ.zero() : SQ.multiply(
      SQ.multiply(SQ.pow(a, n * j), new Q(Binomial.binomial(n, j))), SQ.subtract(SQ.monomial(new Q(n + 1), 0), a)));
  }
}
