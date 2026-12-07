package irvine.oeis.a224;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A224786 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n  / (A(x) - n*x)^n.
 * @author Gregory Morse
 */
public class A224786 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A224786() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.monomial(new Q(1), 0), SQ.pow(SQ.subtract(a,
      SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())), exact(new Q(k)).longValueExact())));
  }
}
