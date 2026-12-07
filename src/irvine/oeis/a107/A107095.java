package irvine.oeis.a107;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A107095 G.f. satisfies: A(A(x)) = (1+x)^2*A(x).
 * @author Gregory Morse
 */
public class A107095 extends CompositionEquation {

  /** Construct the sequence. */
  public A107095() {
    super(0, 0, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 1, SQ.subtract(SQ.multiply(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), 2), iterate(1)),
      iterate(2)));
  }
}
