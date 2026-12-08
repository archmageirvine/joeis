package irvine.oeis.a097;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A097090 G.f. A(x) satisfies: A(A(x)) = x*(1+2*x)^2.
 * @author Gregory Morse
 */
public class A097090 extends CompositionEquation {

  /** Construct the sequence. */
  public A097090() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.multiply(SQ.x(), SQ.pow(SQ.add(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(2), 0), SQ.x())), 2)), iterate(2)));
  }
}
