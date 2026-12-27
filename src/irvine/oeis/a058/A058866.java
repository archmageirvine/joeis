package irvine.oeis.a058;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A058866 Number of 2-trees rooted at an edge.
 * @author Sean A. Irvine
 */
public class A058866 extends Sequence1 {

  // See p. 75 Harary and Palmer

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final CycleIndex A2Z2 = new CycleIndex("A2-S2",
    MultivariateMonomial.create(1, 2, Q.HALF),
    MultivariateMonomial.create(2, 1, Q.HALF.negate())
    );

  protected int mK = 0;
  private Polynomial<Q> mM1 = RING.x(); // A005750
  protected Polynomial<Q> mN1 = RING.zero();
  private Polynomial<Q> mM = RING.x(); // A063687
  protected Polynomial<Q> mN = RING.zero();

  protected void step() {
    if (++mK > 1) {
      final Polynomial<Q> n2 = RING.multiply(mN, Q.TWO);
      mM1 = RING.add(RING.one(), mM.substitutePower(2, mK), n2.substitutePower(2, mK)).shift(1);
      mN1 = A2Z2.apply(RING.add(RING.one(), mM, n2), mK).shift(1);
      final Polynomial<Q> s0 = RING.sum(1, mK, k -> RING.multiply(RING.add(mM1.substitutePower(k.intValue(), mK), mN1.substitutePower(2 * k.intValue(), mK)), new Q(k).reciprocal()));
      mM = RING.subtract(SeriesRing.SQ.toPolynomial(RationalSeriesEnum.EXP.s(s0), mK), RING.one());
      final Polynomial<Q> n12 = RING.multiply(mN1, Q.TWO);
      final Polynomial<Q> s1 = RING.sum(1, mK, k -> RING.multiply(RING.add(mM1.substitutePower(k.intValue(), mK), n12.substitutePower(k.intValue(), mK)), new Q(k).reciprocal()));
      mN = RING.multiply(RING.subtract(RING.subtract(SeriesRing.SQ.toPolynomial(RationalSeriesEnum.EXP.s(s1), mK), RING.one()), mM), Q.TWO.reciprocal());
    }
  }

  @Override
  public Z next() {
    step();
    return mN.coeff(mK).add(mM.coeff(mK)).toZ();
  }
}
