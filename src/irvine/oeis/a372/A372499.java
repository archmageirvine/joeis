package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372499 G.f. satisfies A(A(A(x))) = F(x), where F(x) is the g.f. for A053540(n) = n*9^(n-1).
 * @author Gregory Morse
 */
public class A372499 extends CompositionEquation {

  /** Construct the sequence. */
  public A372499() {
    super(0, 0, 1, 3, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 3, SQ.subtract(SQ.divide(SQ.x(), SQ.pow(SQ.subtract(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(9), 0), SQ.x())), 2)), iterate(3)));
  }
}
