package irvine.oeis.a328;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a010.A010815;

/**
 * A328785 Expansion of q^(-1/3) * (1/3) * b(q)*c(q)/a(q)^2 in powers of q where a(), b(), c() are cubic AGM functions.
 * @author Sean A. Irvine
 */
public class A328785 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mGf;
  private int mN = -1;

  /** Construct the sequence. */
  public A328785() {
    final Series<Z> eta = Series.toZ(Series.create(new A010815()));
    final Series<Z> a = RING.cache(RING.multiply(eta, RING.substitute(eta, 3)));
    final Series<Z> c = RING.divide(a, RING.substitute(a, 2));
    final Series<Z> d = RING.cache(RING.square(c));
    mGf = RING.inverse(RING.add(d, RING.divide(RING.monomial(Z.valueOf(16), 1), RING.square(d))));
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN);
  }
}
