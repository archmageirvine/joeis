package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340360 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} (n+1) * x^n / (1 - x^(n+1)*A(x)^n)^3.
 * @author Gregory Morse
 */
public class A340360 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340360() {
    super(false, (n, j, a) -> SQ.shift(SQ.multiply(SQ.pow(a, n * j), new Q((n + 1) * (j + 1) * (j + 2) / 2)), n * j));
  }
}
