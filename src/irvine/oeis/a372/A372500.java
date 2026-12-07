package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372500 G.f. A(x) satisfies A(A(A(x))) = Sum_{k&gt;=1} k^2 * 9^(k-1) * x^k.
 * @author Gregory Morse
 */
public class A372500 extends CompositionEquation {

  /** Construct the sequence. */
  public A372500() {
    super(0, 0, 1, 3, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 3, SQ.subtract(SQ.divide(SQ.multiply(SQ.x(), SQ.add(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(9), 0), SQ.x()))), SQ.pow(SQ.subtract(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(9), 0), SQ.x())), 3)), iterate(3)));
  }
}
