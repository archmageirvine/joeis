package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.q.Q;

/**
 * A193444 E.g.f.: exp( Sum_{n&gt;=1} n!*x^(2*n)/(2*n)! ) = Sum_{n&gt;=0} a(n)*x^(2*n)/(2*n)!.
 * @author Gregory Morse
 */
public class A193444 extends A193435 {

  /** Construct the sequence. */
  public A193444() {
    super(n -> new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(2 * n)), n -> Functions.FACTORIAL.z(2 * n));
  }
}
