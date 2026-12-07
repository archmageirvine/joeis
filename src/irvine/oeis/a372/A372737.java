package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372737 E.g.f. A(x) satisfies A(A(A(x))) = x * exp(3*x).
 * @author Gregory Morse
 */
public class A372737 extends CompositionEquation {

  /** Construct the sequence. */
  public A372737() {
    super(0, 0, 1, 3, true, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 3, SQ.subtract(SQ.multiply(SQ.x(), RationalSeriesEnum.EXP.s(SQ.multiply(SQ.monomial(new
      Q(3), 0), SQ.x()))), iterate(3)));
  }
}
