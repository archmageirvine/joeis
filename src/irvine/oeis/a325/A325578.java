package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A325578 G.f. A(x) satisfies: 1/(1-x) = Sum_{n&gt;=0} x^n * (1+x)^(n^2) / A(x)^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A325578 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A325578() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.multiply(SQ.pow(SQ.onePlusXToTheN(1), (k + 1) * (k + 1)),
        SQ.pow(a, 1 - (k + 1) * (k + 2) / 2)), k == 1 ? SQ.subtract(a, SQ.one()) : a));
  }
}
