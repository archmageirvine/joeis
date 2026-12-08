package irvine.oeis.a248;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A248603 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * (A(x) + x^n)^n.
 * @author Gregory Morse
 */
public class A248603 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A248603() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.pow(SQ.add(a, SQ.pow(SQ.x(), exact(new Q(k)).longValueExact())), exact(new
      Q(k)).longValueExact()));
  }
}
