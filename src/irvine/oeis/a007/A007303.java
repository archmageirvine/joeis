package irvine.oeis.a007;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007303 Earliest monotonic sequence fixed (apart from signs) under reversion.
 * @author Gregory Morse
 */
public class A007303 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mA = Polynomial.create(Z.ZERO, Z.ONE, Z.TWO, Z.FOUR);
  private final Polynomial<Z> mB = Polynomial.create(Z.ZERO, Z.ONE, Z.TWO.negate(), Z.FOUR);
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN > mA.degree()) {
      // The next two coefficients u, v contribute 2v-2(n+2)u to
      // [x^(n+1)] A(-A(-x)). Choose the least u with v > u.
      final Z c = RING.substitute(mA, mB, mN + 1).coeff(mN + 1).divide2();
      final Z u = mA.coeff(mN - 1).max(c.divide(mN + 1)).add(1);
      final Z v = u.multiply(mN + 2).subtract(c);
      mA.add(u);
      mA.add(v);
      mB.add(u.negate());
      mB.add(v);
    }
    return mA.coeff(mN);
  }
}
