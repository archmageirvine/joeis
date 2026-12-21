package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A325296 G.f. A(x) satisfies: 1 + 2*Sum_{n&gt;=1} x^n*A(x)^(n^2) = Sum_{n&gt;=0} x^n*(1 + A(x)^n)^n.
 * @author Gregory Morse
 */
public class A325296 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A325296() {
    super(1, false, Q::new, (k, a) ->
      SQ.subtract(SQ.pow(SQ.add(SQ.one(), SQ.pow(a, k + 1)), k + 1),
        SQ.multiply(SQ.pow(a, (k + 1) * (k + 1)), Q.TWO)));
  }
}
