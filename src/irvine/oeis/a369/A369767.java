package irvine.oeis.a369;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A369767 Maximal coefficient of Product_{i=1..n} Sum_{j=0..n} x^(i*j).
 * @author Gregory Morse
 */
public class A369767 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    final Polynomial<Z> f = RING.empty();
    for (int j = 0; j <= mN; ++j) {
      f.add(Z.ONE);
    }
    Polynomial<Z> p = RING.one();
    for (int i = 1; i <= mN; ++i) {
      p = RING.multiply(p, f.substitutePower(i, i * mN));
    }
    return java.util.Collections.max(p);
  }
}
