package irvine.oeis.a227;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A227222 G.f. satisfies: A(x) = Sum{n&gt;=0} A( n*x/(1-n*x) ) * x^n, with A(0)=1.
 * @author Gregory Morse
 */
public class A227222 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A227222() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.substitute(a, SQ.divide(SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x()),
      SQ.subtract(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())))));
  }
}
