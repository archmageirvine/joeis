package irvine.oeis.a247;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A247330 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (2 + A(x)^n)^n.
 * @author Gregory Morse
 */
public class A247330 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A247330() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.monomial(new Q(2), 0), SQ.powE(a, new Q(k))), exact(new
      Q(k)).longValueExact()));
  }
}
