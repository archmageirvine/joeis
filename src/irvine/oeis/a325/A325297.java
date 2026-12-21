package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A325297 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n * A(x)^(n*(n+1)/2) = Sum_{n&gt;=0} x^n * (1 + x*A(x))^(n^2).
 * @author Gregory Morse
 */
public class A325297 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A325297() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.add(SQ.one(), SQ.shift(SQ.pow(SQ.add(SQ.one(), SQ.shift(a, 1)), k * k), -1)),
        SQ.pow(a, (k + 1) * (k + 2) / 2)));
  }
}
