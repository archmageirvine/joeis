package irvine.oeis.a371;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A371841 G.f. A(x) satisfies A(A(A(A(A(A(x)))))) = x + 6*x^2 + 36*x^3.
 * @author Gregory Morse
 */
public class A371841 extends CompositionEquation {

  /** Construct the sequence. */
  public A371841() {
    super(0, 0, 1, 6, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 6, SQ.subtract(SQ.add(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(6), 0), SQ.pow(SQ.x(),
      2))), SQ.multiply(SQ.monomial(new Q(36), 0), SQ.pow(SQ.x(), 3))), iterate(6)));
  }
}
