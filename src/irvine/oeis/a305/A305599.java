package irvine.oeis.a305;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A305599 G.f. A(x) satisfies: 0 = Sum_{n&gt;=1} (n*x - A(x))^n, with A(0) = 0, A'(0) = 1.
 * @author Gregory Morse
 */
public class A305599 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A305599() {
    // Solve for A(x)/x.
    super(1, false, Q::new, (k, a) ->
      SQ.pow(SQ.subtract(SQ.multiply(SQ.one(), new Q(k + 1)), a), k + 1));
    setOffset(1);
  }
}
