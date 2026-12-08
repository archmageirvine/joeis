package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372746 E.g.f. A(x) satisfies A(A(A(A(A(x))))) = (exp(5*x) - 1)/5.
 * @author Gregory Morse
 */
public class A372746 extends CompositionEquation {

  /** Construct the sequence. */
  public A372746() {
    super(0, 0, 1, 5, true, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 5, SQ.subtract(SQ.divide(SQ.subtract(RationalSeriesEnum.EXP.s(SQ.multiply(SQ.monomial(new
      Q(5), 0), SQ.x())), SQ.monomial(new Q(1), 0)), new Q(5)), iterate(5)));
  }
}
