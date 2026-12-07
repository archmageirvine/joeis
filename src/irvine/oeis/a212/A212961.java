package irvine.oeis.a212;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A212961 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * ( (A(x)^n + A(-x)^n)/2 )^n.
 * @author Gregory Morse
 */
public class A212961 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A212961() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.divide(SQ.add(SQ.powE(a, new Q(k)), SQ.pow(SQ.substitute(a,
      SQ.negate(SQ.x())), exact(new Q(k)).longValueExact())), SQ.monomial(new Q(2), 0)), exact(new
      Q(k)).longValueExact()));
  }
}
