package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A325219 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n*A(x)^(n^2) = Sum_{n&gt;=0} x^n/(1-n*x)^n.
 * @author Gregory Morse
 */
public class A325219 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A325219() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.add(SQ.one(), SQ.shift(SQ.pow(SQ.oneMinusXToTheN(new Q(k), 1), -k), -1)),
        SQ.pow(a, (k + 1) * (k + 1))));
  }
}
