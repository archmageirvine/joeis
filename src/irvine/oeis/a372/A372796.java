package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372796 E.g.f. A(x) satisfies A(A(A(A(x)))) = (-1/8) * log(1 - 8*x).
 * @author Gregory Morse
 */
public class A372796 extends CompositionEquation {

  /** Construct the sequence. */
  public A372796() {
    super(0, 0, 1, 4, true, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 4, SQ.subtract(SQ.multiply(SQ.divide(SQ.negate(SQ.monomial(new Q(1), 0)), new Q(8)),
      RationalSeriesEnum.LOG1P.s(SQ.subtract(SQ.subtract(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.monomial(new
      Q(8), 0), SQ.x())), SQ.one()))), iterate(4)));
  }
}
