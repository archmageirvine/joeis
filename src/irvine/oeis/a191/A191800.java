package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191800 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^(2*n^2).
 * @author Gregory Morse
 */
public class A191800 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191800() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(2).multiply(new Q(k).pow(exact(new Q(2)).longValueExact()))));
  }
}
