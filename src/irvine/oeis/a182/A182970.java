package irvine.oeis.a182;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A182970 G.f.: A(x) = x*Product_{n&gt;=1} 1/(1 - A_n(x)^n) where A_n(x) denotes the n-th iteration of A(x): A_n(x) = A_{n-1}(A(x)) with A_0(x)=x.
 * @author Gregory Morse
 */
public class A182970 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mA = RING.zero();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Polynomial<Z> g = RING.x();
    Polynomial<Z> product = RING.one();
    for (int k = 1; k < mN; ++k) {
      g = RING.substitute(mA, g, mN - 1);
      final Polynomial<Z> h = RING.pow(g, k, mN - 1);
      product = RING.multiply(product, RING.subtract(RING.one(), h), mN - 1);
    }
    Z c = mN == 1 ? Z.ONE : Z.ZERO;
    for (int k = 1; k < mN; ++k) {
      c = c.subtract(product.coeff(k).multiply(mA.coeff(mN - k)));
    }
    mA = RING.add(mA, RING.monomial(c, mN));
    return c;
  }
}
