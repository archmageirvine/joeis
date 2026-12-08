package irvine.oeis.a107;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A107589 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n*A^(2^(n-1)).
 * @author Gregory Morse
 */
public class A107589 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A107589() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(2).pow(exact(new Q(k).subtract(new Q(1))).longValueExact())));
  }
}
