package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372736 E.g.f. A(x) satisfies A(A(A(A(x)))) = x * exp(4*x).
 * @author Gregory Morse
 */
public class A372736 extends CompositionEquation {

  /** Construct the sequence. */
  public A372736() {
    super(0, 0, 1, 4, true, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 4, SQ.subtract(SQ.multiply(SQ.x(), RationalSeriesEnum.EXP.s(SQ.multiply(SQ.monomial(new
      Q(4), 0), SQ.x()))), iterate(4)));
  }
}
