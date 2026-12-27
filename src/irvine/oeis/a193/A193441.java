package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A193441 E.g.f.: exp( Sum_{n&gt;=1} n!^2*x^(2*n)/(2*n)! ) = Sum_{n&gt;=0} a(n)*x^(2*n)/(2*n)!.
 * @author Gregory Morse
 */
public class A193441 extends A193435 {

  /** Construct the sequence. */
  public A193441() {
    super(n -> new Q(Z.ONE, Binomial.binomial(2 * n, n)), n -> Functions.FACTORIAL.z(2 * n));
  }
}
