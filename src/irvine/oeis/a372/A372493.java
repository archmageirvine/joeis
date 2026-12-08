package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372493 G.f. A(x) satisfies A(A(x)) = Sum_{k&gt;=1} k^2 * 2^(k-1) * x^k.
 * @author Gregory Morse
 */
public class A372493 extends CompositionEquation {

  /** Construct the sequence. */
  public A372493() {
    super(0, 0, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.divide(SQ.multiply(SQ.x(), SQ.add(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(2), 0), SQ.x()))), SQ.pow(SQ.subtract(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(2), 0), SQ.x())), 3)), iterate(2)));
  }
}
