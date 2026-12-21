package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A326287 G.f. A(x) satisfies:  Sum_{n&gt;=0} A(x)^((n+1)^2) * x^n  =  Sum_{n&gt;=0} (1 + A(x)^(n+2))^n * x^n.
 * @author Gregory Morse
 */
public class A326287 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A326287() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.pow(SQ.add(SQ.one(), SQ.pow(a, k + 2)), k), SQ.pow(a, (k + 1) * (k + 1))));
  }
}
