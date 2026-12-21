package irvine.oeis.a340;

import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340935 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n/(1 - x*A(x)^(2*n)).
 * @author Gregory Morse
 */
public class A340935 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340935() {
    super(false, (n, j, a) -> SQ.pow(a, 2 * n * j));
  }
}
