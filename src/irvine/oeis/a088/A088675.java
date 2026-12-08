package irvine.oeis.a088;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A088675 G.f. A(x) satisfies x = (1 + 4*A(x)) * A(A(x)).
 * @author Gregory Morse
 */
public class A088675 extends CompositionEquation {

  /** Construct the sequence. */
  public A088675() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, -2, SQ.subtract(SQ.multiply(SQ.add(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.monomial(new
      Q(4), 0), iterate(1))), iterate(2)), SQ.x()));
  }
}
