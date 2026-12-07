package irvine.oeis.a321;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A321608 G.f.: A(x) = Sum_{n&gt;=0} x^n * (1+x)^(2*n^2) / A(x)^n.
 * @author Gregory Morse
 */
public class A321608 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A321608() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), exact(new
      Q(2).multiply(new Q(k).pow(exact(new Q(2)).longValueExact()))).longValueExact()), SQ.powE(a, new Q(k))));
  }
}
