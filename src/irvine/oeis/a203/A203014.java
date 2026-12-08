package irvine.oeis.a203;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A203014 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (2*A(x)^n - 1)^n.
 * @author Gregory Morse
 */
public class A203014 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A203014() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.subtract(SQ.multiply(SQ.monomial(new Q(2), 0), SQ.powE(a, new
      Q(k))), SQ.monomial(new Q(1), 0)), exact(new Q(k)).longValueExact()));
  }
}
