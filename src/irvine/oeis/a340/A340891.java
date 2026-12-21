package irvine.oeis.a340;

import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340891 G.f. A(x) satisfies: A(x) = (1 - x*A(x)) * Sum_{n&gt;=0} x^n / (1 - x*A(x)^(n+1)).
 * @author Gregory Morse
 */
public class A340891 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340891() {
    super(false, (n, j, a) -> n == 0 ? SQ.zero() : SQ.multiply(SQ.subtract(SQ.one(), SQ.shift(a, 1)), SQ.pow(a, (n + 1) * j)));
  }
}
