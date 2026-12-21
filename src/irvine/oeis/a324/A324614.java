package irvine.oeis.a324;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A324614 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * (1 + n*x)^n / A(x)^(n+1).
 * @author Gregory Morse
 */
public class A324614 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A324614() {
    super(1, false, Q::new, (k, a) -> SQ.pow(SQ.divide(SQ.onePlusXToTheN(new Q(k), 1), a), k));
  }
}
