package irvine.oeis.a232;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A232685 G.f. A(x) = Sum_{n&gt;=0} A_{2*n}(x)^(n+1) where A_{n+1}(x) = A_n(A(x)) with A_0(x)=x and A(0)=0.
 * @author Gregory Morse
 */
public class A232685 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mA = RING.x();
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    Polynomial<Z> g = RING.x();
    Z c = Z.ZERO;
    for (int k = 2; k <= mN; ++k) {
      g = RING.substitute(mA, RING.substitute(mA, g, mN), mN);
      c = c.add(RING.pow(g, k, mN).coeff(mN));
    }
    mA = RING.add(mA, RING.monomial(c, mN));
    return c;
  }
}
