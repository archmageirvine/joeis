package irvine.oeis.a180;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A180420 G.f. A(x) satisfies A(A(x)) = x + A(2*x)^2.
 * @author Gregory Morse
 */
public class A180420 extends CompositionEquation {

  /** Construct the sequence. */
  public A180420() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.add(SQ.x(), SQ.pow(SQ.substitute(iterate(1), SQ.monomial(new Q(2), 1)),
      2)), iterate(2)));
  }
}
