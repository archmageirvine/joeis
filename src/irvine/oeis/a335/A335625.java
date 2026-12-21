package irvine.oeis.a335;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A335625 G.f. A(x) satisfies: Sum_{n&gt;=0} A(x)^(n*(n+1)/2) * x^n = Sum_{n&gt;=0} A(x)^((n+1)^2) * x^(2*n).
 * @author Gregory Morse
 */
public class A335625 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A335625() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.pow(a, k * (k + 1) / 2),
        SQ.shift(SQ.pow(a, (k + 1) * (k + 1)), k)));
  }
}
