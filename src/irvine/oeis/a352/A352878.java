package irvine.oeis.a352;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A352878 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * (A(x) - x^n)^n.
 * @author Gregory Morse
 */
public class A352878 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A352878() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.subtract(a, SQ.pow(SQ.x(), exact(new Q(k)).longValueExact())),
      exact(new Q(k)).longValueExact()));
  }
}
