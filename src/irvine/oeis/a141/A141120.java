package irvine.oeis.a141;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A141120 G.f. A(x) satisfies A(A(A(A(A(x))))) = x + 25*x^2.
 * @author Gregory Morse
 */
public class A141120 extends CompositionEquation {

  /** Construct the sequence. */
  public A141120() {
    super(1, 1, 1, 5, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 5, SQ.subtract(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(25), 0), SQ.pow(SQ.x(), 2))),
      iterate(5)));
  }
}
