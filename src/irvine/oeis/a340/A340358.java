package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340358 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} (n+1) * x^n / (1 - x^(n+1)*A(x))^3.
 * @author Gregory Morse
 */
public class A340358 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340358() {
    super(false, (n, j, a) -> SQ.shift(SQ.multiply(SQ.pow(a, j), new Q((n + 1) * (j + 1) * (j + 2) / 2)), n * j));
  }
}
