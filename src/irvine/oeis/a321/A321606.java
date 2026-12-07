package irvine.oeis.a321;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A321606 G.f.: A(x) = Sum_{n&gt;=0} x^n * (1+x)^(3*n^2) / A(x)^(n^2).
 * @author Gregory Morse
 */
public class A321606 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A321606() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.divide(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), exact(new
      Q(3).multiply(new Q(k).pow(exact(new Q(2)).longValueExact()))).longValueExact()), SQ.powE(a, new
      Q(k).pow(exact(new Q(2)).longValueExact()))));
  }
}
