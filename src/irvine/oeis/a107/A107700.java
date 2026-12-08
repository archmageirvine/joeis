package irvine.oeis.a107;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A107700 G.f. A(x) satisfies: A(A(x)) = x + 2*A(x)^2.
 * @author Gregory Morse
 */
public class A107700 extends CompositionEquation {

  /** Construct the sequence. */
  public A107700() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(2), 0), SQ.pow(iterate(1), 2))),
      iterate(2)));
  }
}
