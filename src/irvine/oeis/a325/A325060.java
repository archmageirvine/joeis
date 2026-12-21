package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A325060 E.g.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * exp(n^2*x) / A(x)^n.
 * @author Gregory Morse
 */
public class A325060 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A325060() {
    super(true, (n, j, a) -> SQ.multiply(SQ.pow(a, -n), new Q(Z.valueOf(n).pow(2 * j), Functions.FACTORIAL.z(j))));
  }
}
