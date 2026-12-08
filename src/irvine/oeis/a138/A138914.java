package irvine.oeis.a138;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A138914 G.f. A(x) satisfies: 5*A(x) = A(A(A(A(x)))) + 4*x + x^2 with A(0)=0.
 * @author Gregory Morse
 */
public class A138914 extends CompositionEquation {

  /** Construct the sequence. */
  public A138914() {
    super(1, 1, 1, 4, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 1, SQ.subtract(SQ.add(SQ.add(iterate(4), SQ.multiply(SQ.monomial(new Q(4), 0), SQ.x())),
      SQ.pow(SQ.x(), 2)), SQ.multiply(SQ.monomial(new Q(5), 0), iterate(1))));
  }
}
