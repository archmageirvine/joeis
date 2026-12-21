package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A341377 E.g.f. A(x) satisfies: A(x) = P(x)/Q(x) where P(x) = Sum_{n&gt;=0} (2^n*x^n/n!) * exp(x*A(x)^n) and Q(x) = Sum_{n&gt;=0} (x^n/n!) * exp(x*A(x)^n).
 * @author Gregory Morse
 */
public class A341377 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A341377() {
    super(true, (n, j, a) -> SQ.divide(
      SQ.multiply(SQ.pow(a, n * j), SQ.subtract(SQ.monomial(new Q(Z.ONE.shiftLeft(n)), 0), a)),
      new Q(Functions.FACTORIAL.z(n).multiply(Functions.FACTORIAL.z(j)))));
  }
}
