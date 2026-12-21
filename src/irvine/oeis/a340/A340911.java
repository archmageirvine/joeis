package irvine.oeis.a340;

import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340911 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n/(1 - x*A(x)^n).
 * @author Gregory Morse
 */
public class A340911 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340911() {
    super(false, (n, j, a) -> SQ.pow(a, n * j));
  }
}
