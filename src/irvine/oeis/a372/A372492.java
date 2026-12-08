package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372492 G.f. satisfies A(A(A(A(x)))) = F(x), where F(x) is the g.f. for A002697(n) = n*4^(n-1).
 * @author Gregory Morse
 */
public class A372492 extends CompositionEquation {

  /** Construct the sequence. */
  public A372492() {
    super(0, 0, 1, 4, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 4, SQ.subtract(SQ.divide(SQ.x(), SQ.pow(SQ.subtract(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(4), 0), SQ.x())), 2)), iterate(4)));
  }
}
