package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A192260 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (1 + A(x))^(2*n) * A(x)^(n^2).
 * @author Gregory Morse
 */
public class A192260 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A192260() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), a), exact(new
      Q(2).multiply(new Q(k))).longValueExact()), SQ.powE(a, new Q(k).pow(exact(new Q(2)).longValueExact()))));
  }
}
