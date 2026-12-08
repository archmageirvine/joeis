package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372698 E.g.f. A(x) satisfies A(A(A(x))) = (-1/3) * log(1 - 3*x).
 * @author Gregory Morse
 */
public class A372698 extends CompositionEquation {

  /** Construct the sequence. */
  public A372698() {
    super(0, 0, 1, 3, true, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 3, SQ.subtract(SQ.multiply(SQ.divide(SQ.negate(SQ.monomial(new Q(1), 0)), new Q(3)),
      RationalSeriesEnum.LOG1P.s(SQ.subtract(SQ.subtract(SQ.monomial(new Q(1), 0), SQ.multiply(SQ.monomial(new
      Q(3), 0), SQ.x())), SQ.one()))), iterate(3)));
  }
}
