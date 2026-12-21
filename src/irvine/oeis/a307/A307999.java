package irvine.oeis.a307;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A307999 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * (1 - (-1)^n*A(x))^(n+1), where A(0) = 0.
 * @author Gregory Morse
 */
public class A307999 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A307999() {
    // Solve for A(x)/x.
    super(1, false, Q::new, (k, a) ->
      SQ.add(SQ.one(), SQ.shift(SQ.pow(SQ.add(SQ.one(), SQ.shift((k & 1) == 0 ? SQ.negate(a) : a, 1)), k + 1), -1)));
    setOffset(1);
  }
}
