package irvine.oeis.a177;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A177487 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^(n(n+1)/2) * (A(x) + x)^n.
 * @author Gregory Morse
 */
public class A177487 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A177487() {
    super(1, false, k -> new Q(k).multiply(new Q(k).add(Q.ONE)).divide(Q.TWO), (k, a) -> SQ.pow(SQ.add(a, SQ.x()),
      exact(new Q(k)).longValueExact()));
  }
}
