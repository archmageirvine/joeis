package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitDoubleSum;

/**
 * A340357 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} (n+1) * x^n / (1 - x^(n+1)*A(x)).
 * @author Gregory Morse
 */
public class A340357 extends ImplicitDoubleSum {

  /** Construct the sequence. */
  public A340357() {
    super(false, (n, j, a) -> SQ.shift(SQ.multiply(SQ.pow(a, j), new Q(n + 1)), n * j));
  }
}
