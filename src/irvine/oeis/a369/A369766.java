package irvine.oeis.a369;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A369766 Maximal coefficient of Product_{i=1..n} Sum_{j=0..i} x^(i*j).
 * @author Gregory Morse
 */
public class A369766 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;
  private Polynomial<Z> mP = RING.one();

  @Override
  public Z next() {
    ++mN;
    final Polynomial<Z> f = RING.empty();
    for (int j = 0; j <= mN; ++j) {
      f.add(Z.ONE);
    }
    if (mN > 0) {
      mP = RING.multiply(mP, f.substitutePower(mN, mN * mN));
    }
    return java.util.Collections.max(mP);
  }
}
