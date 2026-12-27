package irvine.oeis.a002;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A002572 Number of partitions of 1 into n powers of 1/2; or (according to one definition of "binary") the number of binary rooted trees.
 * @author Sean A. Irvine
 */
public class A002572 extends Sequence1 {

  // Based on pari code by Joerg Arndt
  // Uses g.f. as given in the Elsholtz/Heuberger/Prodinger reference

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private int mN = -1;
  private int mLimit = 0;
  private Polynomial<Z> mCounts = RING.one();

  protected int base() {
    return 2;
  }

  private int f(final int k) {
    final int t = base();
    return (int) ((1 - Math.pow(t, k)) / (1 - t));
  }

  private Polynomial<Z> la(final int j) {
    Polynomial<Z> den = RING.one();
    int num = 0;
    for (int k = 1; k <= j; ++k) {
      final int fk = f(k);
      num += fk;
      den = RING.multiply(den, RING.oneMinusXToTheN(fk), mLimit);
    }
    return num > mLimit ? RING.zero() : SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.monomial(Z.ONE, num), den), mLimit);
  }

  private Polynomial<Z> numDen(final int limit) {
    Polynomial<Z> num = RING.zero();
    Polynomial<Z> den = RING.zero();
    for (int j = 0; j <= limit; ++j) {
      final int fj = f(j);
      if (fj > mLimit) {
        break;
      }
      final Polynomial<Z> laj = la(j);
      num = RING.signedAdd((j & 1) == 0, num, laj.shift(fj));
      den = RING.signedAdd((j & 1) == 0, den, laj);
    }
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(num, den), mLimit);
  }

  @Override
  public Z next() {
    if (++mN > mLimit) {
      mLimit = 2 * mN;
      final int limit = 2 + (int) (2 * Math.ceil(Math.log(mLimit) / Math.log(base())));
      mCounts = numDen(limit);
    }
    return mCounts.coeff(mN);
  }
}
