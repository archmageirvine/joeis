package irvine.oeis.a396;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A396102 G.f. A(x) satisfies A(A(A(x))) = (1+x) * A(A(x)).
 * @author Gregory Morse
 */
public class A396102 extends CompositionEquation {

  /** Construct the sequence. */
  public A396102() {
    super(1, 1, 1, 3, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 1, SQ.subtract(SQ.multiply(SQ.add(SQ.monomial(new Q(1), 0), SQ.x()), iterate(2)),
      iterate(3)));
  }
}
