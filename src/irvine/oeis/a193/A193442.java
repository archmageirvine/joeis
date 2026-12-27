package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A193442 E.g.f.: exp( Sum_{n&gt;=1} x^(2*n)/A000108(n) ) = Sum_{n&gt;=0} a(n)*x^(2*n)/(2*n)!, where A000108 is the Catalan numbers.
 * @author Gregory Morse
 */
public class A193442 extends A193435 {

  /** Construct the sequence. */
  public A193442() {
    super(n -> new Q(Z.valueOf(n + 1), Binomial.binomial(2 * n, n)), n -> Functions.FACTORIAL.z(2 * n));
  }
}
