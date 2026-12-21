package irvine.oeis.a187;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A187001 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*[Sum_{k=0..n} C(n,k)^3 *x^k* A(x)^(3k)].
 * @author Gregory Morse
 */
public class A187001 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A187001() {
    super(false, (n, j, a) -> j > n ? SQ.zero() : SQ.multiply(SQ.pow(a, 3 * j), new Q(Binomial.binomial(n, j).pow(3))));
  }
}
