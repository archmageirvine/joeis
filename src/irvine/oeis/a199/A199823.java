package irvine.oeis.a199;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A199823 G.f. A(x) satisfies A(A(x)) = (x+2*x^2)/(1-2*x-4*x^2).
 * @author Gregory Morse
 */
public class A199823 extends CompositionEquation {

  /** Construct the sequence. */
  public A199823() {
    super(0, 0, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.divide(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(2), 0), SQ.pow(SQ.x(),
      2))), SQ.subtract(SQ.subtract(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.monomial(new Q(2), 0), SQ.x())),
      SQ.multiply(SQ.monomial(new Q(4), 0), SQ.pow(SQ.x(), 2)))), iterate(2)));
  }
}
