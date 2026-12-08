package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372520 G.f. A(x) satisfies A(A(A(A(A(x))))) = Sum_{k&gt;=1} k * 25^(k-1) * x^k.
 * @author Gregory Morse
 */
public class A372520 extends CompositionEquation {

  /** Construct the sequence. */
  public A372520() {
    super(0, 0, 1, 5, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 5, SQ.subtract(SQ.divide(SQ.x(), SQ.pow(SQ.subtract(SQ.monomial(new Q(1), 0),
      SQ.multiply(SQ.monomial(new Q(25), 0), SQ.x())), 2)), iterate(5)));
  }
}
