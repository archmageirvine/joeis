package irvine.oeis.a373;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A373314 Expansion of g.f. A(x) satisfying A(A(x)) - 4*A(A(A(x)))^2 = x.
 * @author Gregory Morse
 */
public class A373314 extends CompositionEquation {

  /** Construct the sequence. */
  public A373314() {
    super(1, 1, 1, 3, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.x(), SQ.subtract(iterate(2), SQ.multiply(SQ.monomial(new Q(4), 0),
      SQ.pow(iterate(3), 2)))));
  }
}
