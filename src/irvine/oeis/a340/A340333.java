package irvine.oeis.a340;

import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340333 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n/(1 - x^2*A(x)^n).
 * @author Gregory Morse
 */
public class A340333 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340333() {
    super(false, (n, j, a) -> SQ.shift(SQ.pow(a, n * j), j));
  }
}
