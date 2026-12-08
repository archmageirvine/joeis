package irvine.oeis.a138;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A138739 G.f. A(x) satisfies: A(A(x)) = 3*A(x) - 2*x - x^2 with A(0)=0.
 * @author Gregory Morse
 */
public class A138739 extends CompositionEquation {

  /** Construct the sequence. */
  public A138739() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, -1, SQ.subtract(SQ.subtract(SQ.subtract(SQ.multiply(SQ.monomial(new Q(3), 0), iterate(1)),
      SQ.multiply(SQ.monomial(new Q(2), 0), SQ.x())), SQ.pow(SQ.x(), 2)), iterate(2)));
  }
}
