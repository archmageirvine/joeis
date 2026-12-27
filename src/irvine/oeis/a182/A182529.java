package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.oeis.a193.A193435;

/**
 * A182529 E.g.f.: exp( Sum_{n&gt;=1} x^n * Sum_{k=1..n} 1/k^2 )  =  Sum_{n&gt;=0} a(n)*x^n/n!^2.
 * @author Gregory Morse
 */
public class A182529 extends A193435 {

  /** Construct the sequence. */
  public A182529() {
    super(n -> Rationals.SINGLETON.sum(1, n, k -> new Q(1, (long) k * k)), n -> Functions.FACTORIAL.z(n).square());
  }
}
