package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A326424 G.f. A(x) satisfies: Sum_{n&gt;=0} A(x)^(n*(n+1)/2) * x^n  =  Sum_{n&gt;=0} (1+x)^(n*(n-1)/2) * x^n.
 * @author Gregory Morse
 */
public class A326424 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A326424() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.add(SQ.one(), SQ.shift(SQ.pow(SQ.onePlusXToTheN(1), k * (k - 1) / 2), -1)),
        SQ.pow(a, (k + 1) * (k + 2) / 2)));
  }
}
