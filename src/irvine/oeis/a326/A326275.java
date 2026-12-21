package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A326275 G.f. A(x) satisfies:  Sum_{n&gt;=0} A(x)^((n+1)^2) * x^n  =  Sum_{n&gt;=0} (1 + A(x)^(n+1))^n * x^n.
 * @author Gregory Morse
 */
public class A326275 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A326275() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.pow(SQ.add(SQ.one(), SQ.pow(a, k + 1)), k), SQ.pow(a, (k + 1) * (k + 1))));
  }
}
