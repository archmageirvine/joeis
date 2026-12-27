package irvine.oeis.a324;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A324957 a(n) is the coefficient of y^(n-1) in Product_{k=0..n-2} (n + (n + k)*y + n*y^2), for n &gt;= 1.
 * @author Gregory Morse
 */
public class A324957 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN;

  @Override
  public Z next() {
    ++mN;
    Polynomial<Z> f = RING.one();
    for (int k = 0; k < mN - 1; ++k) {
      f = RING.multiply(f, Polynomial.create(mN, mN + (long) k, mN), mN - 1);
    }
    return f.coeff(mN - 1);
  }
}
