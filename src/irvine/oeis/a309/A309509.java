package irvine.oeis.a309;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A309509 G.f. satisfies A(A(x)) = F(x), where F(x) is the g.f. for A001787(n) = n*2^(n-1).
 * @author Gregory Morse
 */
public class A309509 extends CompositionEquation {

  /** Construct the sequence. */
  public A309509() {
    super(0, 0, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.divide(SQ.x(), SQ.pow(SQ.subtract(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(2), 0), SQ.x())), 2)), iterate(2)));
  }
}
