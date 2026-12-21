package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A325576 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * (1+x)^(n*(n+1)*(n+2)/6) / A(x)^(n+1).
 * @author Gregory Morse
 */
public class A325576 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A325576() {
    super(1, false, Q::new, (k, a) ->
      SQ.multiply(SQ.pow(SQ.onePlusXToTheN(1), k * (k + 1) * (k + 2) / 6), SQ.pow(a, -k)));
  }
}
