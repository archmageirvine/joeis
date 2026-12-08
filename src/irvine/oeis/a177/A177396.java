package irvine.oeis.a177;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A177396 G.f. satisfies: x = A(x) - 2*A(A(x))^2 + A(A(A(x)))^3.
 * @author Gregory Morse
 */
public class A177396 extends CompositionEquation {

  /** Construct the sequence. */
  public A177396() {
    super(1, 1, 1, 3, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, -1, SQ.subtract(SQ.add(SQ.subtract(iterate(1), SQ.multiply(SQ.monomial(new Q(2), 0),
      SQ.pow(iterate(2), 2))), SQ.pow(iterate(3), 3)), SQ.x()));
  }
}
