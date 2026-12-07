package irvine.oeis.a141;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A141121 G.f. A(x) satisfies A(A(A(A(A(A(x)))))) = x + 36*x^2.
 * @author Gregory Morse
 */
public class A141121 extends CompositionEquation {

  /** Construct the sequence. */
  public A141121() {
    super(1, 1, 1, 6, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 6, SQ.subtract(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(36), 0), SQ.pow(SQ.x(), 2))),
      iterate(6)));
  }
}
