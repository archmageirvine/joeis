package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191803 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^(5*n^2).
 * @author Gregory Morse
 */
public class A191803 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191803() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(5).multiply(new Q(k).pow(exact(new Q(2)).longValueExact()))));
  }
}
