package irvine.oeis.a199;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A199409 G.f. satisfies: A(x) = Sum_{n&gt;=0} A(x)^n * x^(n^2) * (1 - x^(2*n+1))/(1 - x).
 * @author Gregory Morse
 */
public class A199409 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A199409() {
    super(1, false, k -> new Q(k).pow(exact(new Q(2)).longValueExact()), (k, a) -> SQ.divide(SQ.multiply(SQ.powE(a, new
      Q(k)), SQ.subtract(SQ.monomial(new Q(1), 0), SQ.pow(SQ.x(), exact(new Q(2).multiply(new Q(k)).add(new
      Q(1))).longValueExact()))), SQ.subtract(SQ.monomial(new Q(1), 0), SQ.x())));
  }
}
