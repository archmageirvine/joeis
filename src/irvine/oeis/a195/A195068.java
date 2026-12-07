package irvine.oeis.a195;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A195068 G.f. satisfies: A(x) = Sum{n&gt;=0} x^n * A(n*x)^n.
 * @author Gregory Morse
 */
public class A195068 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A195068() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())),
      exact(new Q(k)).longValueExact()));
  }
}
