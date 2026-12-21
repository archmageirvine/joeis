package irvine.oeis.a187;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A187000 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*[Sum_{k=0..n} C(n,k)^3 *x^k* A(x)^(2k)].
 * @author Gregory Morse
 */
public class A187000 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A187000() {
    super(false, (n, j, a) -> j > n ? SQ.zero() : SQ.multiply(SQ.pow(a, 2 * j), new Q(Binomial.binomial(n, j).pow(3))));
  }
}
