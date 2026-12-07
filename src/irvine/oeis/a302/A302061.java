package irvine.oeis.a302;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A302061 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * (A(x) + (1+x)^n)^n.
 * @author Gregory Morse
 */
public class A302061 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A302061() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(a, SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), exact(new
      Q(k)).longValueExact())), exact(new Q(k)).longValueExact()));
  }
}
