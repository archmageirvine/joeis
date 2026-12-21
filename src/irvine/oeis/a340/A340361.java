package irvine.oeis.a340;

import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340361 G.f. A(x) satisfies: A(x) = (1-x) * Sum_{n&gt;=0} x^n / (1 - x*A(x)^n).
 * @author Gregory Morse
 */
public class A340361 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340361() {
    super(false, (n, j, a) -> n == 0 ? SQ.zero() : SQ.multiply(SQ.subtract(SQ.one(), SQ.x()), SQ.pow(a, n * j)));
  }
}
