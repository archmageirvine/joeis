package irvine.oeis.a138;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A138915 G.f. A(x) satisfies: 6*A(x) = A(A(A(A(A(x))))) + 5*x + x^2 with A(0)=0.
 * @author Gregory Morse
 */
public class A138915 extends CompositionEquation {

  /** Construct the sequence. */
  public A138915() {
    super(1, 1, 1, 5, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 1, SQ.subtract(SQ.add(SQ.add(iterate(5), SQ.multiply(SQ.monomial(new Q(5), 0), SQ.x())),
      SQ.pow(SQ.x(), 2)), SQ.multiply(SQ.monomial(new Q(6), 0), iterate(1))));
  }
}
