package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340359 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} (n+1) * x^n / (1 - x^(n+1)*A(x)^n).
 * @author Gregory Morse
 */
public class A340359 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340359() {
    super(false, (n, j, a) -> SQ.shift(SQ.multiply(SQ.pow(a, n * j), new Q(n + 1)), n * j));
  }
}
