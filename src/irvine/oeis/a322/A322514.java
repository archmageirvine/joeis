package irvine.oeis.a322;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A322514 a(n) = [x^(n^2)] (Sum_{k=0..2*n} (k+1)*x^k)^n.
 * @author Gregory Morse
 */
public class A322514 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    final Polynomial<Z> p = RING.empty();
    for (int k = 0; k <= 2 * n; ++k) {
      p.add(Z.valueOf(k + 1));
    }
    return RING.pow(p, n, n * n).coeff(n * n);
  }
}
