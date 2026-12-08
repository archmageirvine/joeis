package irvine.oeis.a203;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A203000 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (A(x)^n + 1)^n.
 * @author Gregory Morse
 */
public class A203000 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A203000() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(SQ.powE(a, new Q(k)), SQ.monomial(new Q(1), 0)), exact(new
      Q(k)).longValueExact()));
  }
}
