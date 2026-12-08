package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372747 E.g.f. A(x) satisfies A(A(A(A(A(x))))) = (-1/5) * log(1 - 5*x).
 * @author Gregory Morse
 */
public class A372747 extends CompositionEquation {

  /** Construct the sequence. */
  public A372747() {
    super(0, 0, 1, 5, true, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 5, SQ.subtract(SQ.multiply(SQ.divide(SQ.negate(SQ.monomial(new Q(1), 0)), new Q(5)),
      RationalSeriesEnum.LOG1P.s(SQ.subtract(SQ.subtract(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.monomial(new
      Q(5), 0), SQ.x())), SQ.one()))), iterate(5)));
  }
}
