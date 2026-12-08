package irvine.oeis.a195;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A195154 G.f. A(x) satisfies: A(A(x)) = (1+x-x^2)*A(x).
 * @author Gregory Morse
 */
public class A195154 extends CompositionEquation {

  /** Construct the sequence. */
  public A195154() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 1, SQ.subtract(SQ.multiply(SQ.subtract(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()),
      SQ.pow(SQ.x(), 2)), iterate(1)), iterate(2)));
  }
}
