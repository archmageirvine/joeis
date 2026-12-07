package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372537 G.f. A(x) satisfies A(A(A(A(x)))) = x + 4*x^2 + 16*x^3.
 * @author Gregory Morse
 */
public class A372537 extends CompositionEquation {

  /** Construct the sequence. */
  public A372537() {
    super(0, 0, 1, 4, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 4, SQ.subtract(SQ.add(SQ.add(SQ.x(), SQ.multiply(SQ.monomial(new Q(4), 0), SQ.pow(SQ.x(),
      2))), SQ.multiply(SQ.monomial(new Q(16), 0), SQ.pow(SQ.x(), 3))), iterate(4)));
  }
}
