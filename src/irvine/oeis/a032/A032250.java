package irvine.oeis.a032;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A032250 "DHK[ n ](2n)" (bracelet, identity, unlabeled, n parts, evaluated at 2n) transform of 1,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032250 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 0;

  private Polynomial<Z> f(final int k, final int shift, final int m) {
    final int s = m - shift * k;
    Polynomial<Z> sum = RING.zero();
    for (final Z dd : Jaguar.factor(k).divisors()) {
      final int d = dd.intValue();
      final Z phi = Functions.PHI.z(dd);
      final Polynomial<Z> t = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.one(), RING.pow(RING.oneMinusXToTheN(d * shift), k / d, s)), s);
      sum = RING.add(sum, RING.multiply(t, phi));
    }
    sum = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(sum, Z.valueOf(k)), s);
    final Polynomial<Z> u = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.onePlusXToTheN(shift), RING.pow(RING.oneMinusXToTheN(2 * shift), k / 2 + 1, s)), s);
    sum = RING.subtract(sum, u).shift(shift * k);
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(sum, Z.TWO), m);
  }

  @Override
  public Z next() {
    if (++mN <= 3) {
      return Z.ONE;
    }
    Polynomial<Z> sum = RING.zero();
    for (final Z dd : Jaguar.factor(mN).divisors()) {
      final int d = dd.intValue();
      final int mu = Functions.MOBIUS.i(d);
      if (mu != 0) {
        sum = RING.signedAdd(mu == 1, sum, f(mN / d, d, 2 * mN));
      }
    }
    return sum.coeff(2L * mN);
  }
}
