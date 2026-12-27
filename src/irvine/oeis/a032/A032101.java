package irvine.oeis.a032;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A032101 Number of dyslexic identity planted planar trees with n+1 nodes.
 * @author Sean A. Irvine
 */
public class A032101 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mA = RING.empty();
  private int mN = 0;
  {
    mA.add(Z.ZERO);
  }

  static Polynomial<Z> bhk(final Polynomial<Z> p) {
    final Polynomial<Z> t = RING.subtract(RING.one(), p);
    final Polynomial<Z> u = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.add(RING.one(), p), t.substitutePower(2, p.degree())), p.degree());
    final Polynomial<Z> v = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.one(), t), p.degree());
    return RING.add(p, SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.subtract(v, u), Z.TWO), p.degree()));
  }

  protected Z start() {
    return Z.ONE;
  }

  @Override
  public Z next() {
    if (++mN < 3) {
      mA.add(start());
      return start();
    }
    final Z t = bhk(mA).coeff(mN - 1);
    mA.add(t);
    return t;
  }
}
