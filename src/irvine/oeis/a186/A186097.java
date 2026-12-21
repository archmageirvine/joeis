package irvine.oeis.a186;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A186097 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*[Sum_{k=0..n} C(n,k)^3 *x^k* A(x)^k].
 * @author Gregory Morse
 */
public class A186097 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A186097() {
    super(false, (n, j, a) -> j > n ? SQ.zero() : SQ.multiply(SQ.pow(a, j), new Q(Binomial.binomial(n, j).pow(3))));
  }
}
