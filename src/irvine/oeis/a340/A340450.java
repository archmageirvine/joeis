package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340450 E.g.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * exp(x^(n+1)*A(x)).
 * @author Gregory Morse
 */
public class A340450 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340450() {
    super(true, (n, j, a) -> SQ.shift(SQ.divide(SQ.pow(a, j), new Q(Functions.FACTORIAL.z(j))), n * j));
  }
}
