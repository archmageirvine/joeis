package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A214933 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * exp(n*x*A(x)^n) / n!.
 * @author Gregory Morse
 */
public class A214933 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A214933() {
    super(true, (n, j, a) -> SQ.multiply(SQ.pow(a, n * j),
      new Q(Z.valueOf(n).pow(j), Functions.FACTORIAL.z(n).multiply(Functions.FACTORIAL.z(j)))));
  }
}
