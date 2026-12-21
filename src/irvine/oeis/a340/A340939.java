package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340939 E.g.f. A(x) satisfies: A(x) = P(x)/Q(x) where P(x) = Sum_{n&gt;=0} (n+1)*x^n*A(x)^(2*n)*exp(x*A(x)^n)/n! and Q(x) = Sum_{n&gt;=0} x^n*A(x)^n*exp(x*A(x)^(n+1))/n!.
 * @author Gregory Morse
 */
public class A340939 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340939() {
    super(true, (n, j, a) -> SQ.divide(
      SQ.subtract(SQ.multiply(SQ.pow(a, 2 * n + n * j), new Q(n + 1)), SQ.pow(a, n + (n + 1) * j + 1)),
      new Q(Functions.FACTORIAL.z(n).multiply(Functions.FACTORIAL.z(j)))));
  }
}
