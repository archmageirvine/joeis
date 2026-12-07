package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A176719 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} 2*x^n * A(x)^(n^2).
 * @author Gregory Morse
 */
public class A176719 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A176719() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.monomial(new Q(2), 0), SQ.powE(a, new Q(k).pow(exact(new
      Q(2)).longValueExact()))));
  }
}
