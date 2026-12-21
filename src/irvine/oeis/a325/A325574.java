package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A325574 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (-x)^n * (A(x)^n + (-1)^n)^n.
 * @author Gregory Morse
 */
public class A325574 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A325574() {
    super(1, false, Q::new, (k, a) ->
      (k & 1) == 1 ? SQ.pow(SQ.add(SQ.pow(a, k + 1), SQ.one()), k + 1)
        : SQ.negate(SQ.pow(SQ.subtract(SQ.pow(a, k + 1), SQ.one()), k + 1)));
  }
}
