package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A372795 E.g.f. A(x) satisfies A(A(A(A(x)))) = (exp(8*x) - 1)/8.
 * @author Gregory Morse
 */
public class A372795 extends CompositionEquation {

  /** Construct the sequence. */
  public A372795() {
    super(0, 0, 1, 4, true, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 4, SQ.subtract(SQ.divide(SQ.subtract(RationalSeriesEnum.EXP.s(SQ.multiply(SQ.monomial(new
      Q(8), 0), SQ.x())), SQ.monomial(new Q(1), 0)), new Q(8)), iterate(4)));
  }
}
