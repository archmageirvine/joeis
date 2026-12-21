package irvine.oeis.a340;

import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340334 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^n/(1 - x^2*A(x)^(n+1)).
 * @author Gregory Morse
 */
public class A340334 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340334() {
    super(false, (n, j, a) -> SQ.shift(SQ.pow(a, n + (n + 1) * j), j));
  }
}
