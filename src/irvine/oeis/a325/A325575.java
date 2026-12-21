package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A325575 G.f. A(x) satisfies: 1/(1-x) = Sum_{n&gt;=0} x^n * ((1+x)^n - A(x))^n, where A(0) = 0.
 * @author Gregory Morse
 */
public class A325575 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A325575() {
    // Solve for A(x)/x.
    super(1, false, Q::new, (k, a) ->
      SQ.shift(SQ.pow(SQ.subtract(SQ.pow(SQ.onePlusXToTheN(1), k + 1), SQ.shift(a, 1)), k + 1), -1));
    setOffset(1);
  }
}
