package irvine.oeis.a220;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A220110 Expansion of A(x) satisfying A(A(x)) = x+2x^2+4x^3.
 * @author Gregory Morse
 */
public class A220110 extends CompositionEquation {

  /** Construct the sequence. */
  public A220110() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.add(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(2), 0), SQ.pow(SQ.x(),
      2))), SQ.multiply(SQ.monomial(new Q(4), 0), SQ.pow(SQ.x(), 3))), iterate(2)));
  }
}
