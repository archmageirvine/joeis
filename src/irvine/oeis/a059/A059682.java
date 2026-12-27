package irvine.oeis.a059;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A059682 Triangle T(n,k) giving number of 2 X k polyominoes with n cells (n &gt;= 2, 1&lt;=k&lt;=n-1).
 * @author Sean A. Irvine
 */
public class A059682 extends Sequence2 {

  private static final PolynomialRing<Z> INNER = new PolynomialRing<>("y", Integers.SINGLETON);
  private static final PolynomialRing<Polynomial<Z>> RING = new PolynomialRing<>(INNER);
  private static final Polynomial<Polynomial<Z>> NUM = RING.create(Arrays.asList(
    INNER.zero(),
    Polynomial.create(0, 0, 1),
    Polynomial.create(0, 0, 0, -1, -1),
    Polynomial.create(0, 0, 0, 0, 1, 0, -1),
    Polynomial.create(0, 0, 0, 0, 0, -1, 0, 0, 1),
    Polynomial.create(0, 0, 0, 0, 0, 0, 0, 1, -2, 1),
    Polynomial.create(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1),
    Polynomial.create(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 1)
  ));
  private static final Polynomial<Polynomial<Z>> DEN = RING.create(Arrays.asList(
    INNER.one(),
    Polynomial.create(0, -2, -2),
    Polynomial.create(0, 0, 0, 2),
    Polynomial.create(0, 0, 0, 2, 2, 2, 2),
    Polynomial.create(0, 0, 0, 0, -1, -2, -4, -2, -1),
    Polynomial.create(0, 0, 0, 0, 0, 0, 0, 2, 2),
    Polynomial.create(0, 0, 0, 0, 0, 0, 0, 0, 0, -2),
    INNER.zero(),
    INNER.monomial(Z.ONE, 12)
  ));

  private int mN = 1;
  private int mM = 1;
  private final Polynomial<Polynomial<Z>> mGf = RING.empty();

  @Override
  public Z next() {
    if (++mM >= mN) {
      ++mN;
      mM = 1;
    }
    while (mGf.size() <= mM) {
      final int k = mGf.size();
      Polynomial<Z> t = NUM.coeff(k);
      for (int j = 1; j <= Math.min(k, DEN.degree()); ++j) {
        t = INNER.subtract(t, INNER.multiply(DEN.coeff(j), mGf.coeff(k - j)));
      }
      mGf.add(t);
    }
    return mGf.coeff(mM).coeff(mN);
  }
}
