package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372521 G.f. A(x) satisfies A(A(A(A(A(x))))) = x + 5*x^2 + 25*x^3.
 * @author Gregory Morse
 */
public class A372521 extends CompositionEquation {

  /** Construct the sequence. */
  public A372521() {
    super(0, 0, 1, 5, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 5, SQ.subtract(SQ.add(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(5), 0), SQ.pow(SQ.x(),
      2))), SQ.multiply(SQ.monomial(new Q(25), 0), SQ.pow(SQ.x(), 3))), iterate(5)));
  }
}
