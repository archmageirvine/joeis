package irvine.oeis.a216;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A216969 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(x)^(n^2) * A(-x)^(n^2).
 * @author Gregory Morse
 */
public class A216969 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A216969() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.powE(a, new Q(k).pow(exact(new Q(2)).longValueExact())),
      SQ.pow(SQ.substitute(a, SQ.negate(SQ.x())), exact(new Q(k).pow(exact(new
      Q(2)).longValueExact())).longValueExact())));
  }
}
