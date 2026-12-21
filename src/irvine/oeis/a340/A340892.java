package irvine.oeis.a340;

import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340892 G.f. A(x) satisfies: A(x) = (1 - x*A(x)) * Sum_{n&gt;=0} x^n*A(x)^n / (1 - x*A(x)^(n+1)).
 * @author Gregory Morse
 */
public class A340892 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340892() {
    super(false, (n, j, a) -> n == 0 ? SQ.zero() : SQ.multiply(SQ.subtract(SQ.one(), SQ.shift(a, 1)), SQ.pow(a, n + (n + 1) * j)));
  }
}
