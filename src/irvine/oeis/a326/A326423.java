package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A326423 G.f. A(x) satisfies: Sum_{n&gt;=0} A(x)^(n*(n+1)/2) * x^n  =  Sum_{n&gt;=0} x^n / (1-x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A326423 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A326423() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.add(SQ.one(), SQ.shift(SQ.pow(SQ.oneMinusXToTheN(1), -k * (k - 1) / 2), -1)),
        SQ.pow(a, (k + 1) * (k + 2) / 2)));
  }
}
