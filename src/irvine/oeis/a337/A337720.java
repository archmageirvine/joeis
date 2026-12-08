package irvine.oeis.a337;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A337720 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} (1 + x*(1+x)^n)^n * x^n / A(x)^n.
 * @author Gregory Morse
 */
public class A337720 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A337720() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.x(),
      SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), exact(new Q(k)).longValueExact()))), exact(new
      Q(k)).longValueExact()), SQ.powE(a, new Q(k))));
  }
}
