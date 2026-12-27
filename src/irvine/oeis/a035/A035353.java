package irvine.oeis.a035;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.WeighTransformSequence;

/**
 * A035353 Number of asymmetric rooted polygonal cacti with bridges (mixed Husimi trees).
 * @author Sean A. Irvine
 */
public class A035353 extends Sequence0 {

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  protected Polynomial<Z> mA = RING.empty();
  protected int mN = -1;

  static Polynomial<Z> bhk(final Polynomial<Z> p, final int n) {
    final Polynomial<Z> p1 = RING.subtract(RING.one(), p);
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Series<Z> a = ring.divide(ring.one(), ring.create(p1));
    final Series<Z> b = ring.divide(ring.create(RING.add(RING.one(), p)), ring.create(p1.substitutePower(2, n)));
    final Polynomial<Z> t = RING.empty();
    for (int k = 0; k <= n; ++k) {
      t.add(a.coeff(k).subtract(b.coeff(k)).divide2());
    }
    return RING.add(p, t);
  }

  @Override
  public Z next() {
    if (++mN <= 1) {
      mA.add(Z.valueOf(mN));
    } else {
      final WeighTransformSequence wt = new WeighTransformSequence(new FiniteSequence(bhk(mA, mN)));
      for (int k = 0; k < mN - 1; ++k) {
        wt.next();
      }
      mA.add(wt.next());
    }
    return mA.coeff(mN);
  }
}
