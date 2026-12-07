package irvine.oeis.a220;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A220288 G.f. A(x) satisfies A(A(A(x))) = x+3*x^2+9*x^3.
 * @author Gregory Morse
 */
public class A220288 extends CompositionEquation {

  /** Construct the sequence. */
  public A220288() {
    super(1, 1, 1, 3, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 3, SQ.subtract(SQ.add(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(3), 0), SQ.pow(SQ.x(),
      2))), SQ.multiply(SQ.monomial(new Q(9), 0), SQ.pow(SQ.x(), 3))), iterate(3)));
  }
}
