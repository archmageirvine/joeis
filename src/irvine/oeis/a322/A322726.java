package irvine.oeis.a322;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A322726 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * (3 + x*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A322726 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A322726() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.monomial(new Q(3), 0), SQ.multiply(SQ.x(), SQ.powE(a, new
      Q(k)))), exact(new Q(k)).longValueExact()));
  }
}
