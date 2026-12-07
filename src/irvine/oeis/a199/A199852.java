package irvine.oeis.a199;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A199852 E.g.f. A(x) satisfies A(A(x)) = x * exp(2*x).
 * @author Gregory Morse
 */
public class A199852 extends CompositionEquation {

  /** Construct the sequence. */
  public A199852() {
    super(1, 1, 1, 2, true, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.multiply(SQ.x(), RationalSeriesEnum.EXP.s(SQ.multiply(SQ.monomial(new
      Q(2), 0), SQ.x()))), iterate(2)));
  }
}
