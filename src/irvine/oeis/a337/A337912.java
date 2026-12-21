package irvine.oeis.a337;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A337912 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n * A(x)^(n*(n-1)/2) = 2 - Sum_{n&gt;=0} (-x)^n * A(x)^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A337912 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A337912() {
    super(1, false, Q::new, (k, a) ->
      SQ.add(SQ.pow(a, k * (k + 1) / 2),
        SQ.multiply(SQ.pow(a, (k + 1) * (k + 2) / 2), (k & 1) == 1 ? Q.ONE : Q.NEG_ONE)));
  }
}
