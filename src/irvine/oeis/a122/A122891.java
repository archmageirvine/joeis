package irvine.oeis.a122;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A122891 Column sums of triangle A122890.
 * @author Gregory Morse
 */
public class A122891 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;

  @Override
  public Z next() {
    // Sum the numerator column using [x^k] f^(t)(1+x) to sum the binomial weights.
    Polynomial<Z> p = Polynomial.create(1, 1);
    Z sum = Z.ZERO;
    for (int k = ++mN; k >= 0; --k) {
      sum = (k & 1) == 0 ? sum.add(p.coeff(k)) : sum.subtract(p.coeff(k));
      if (k > 0) {
        p = RING.add(p, RING.multiply(p, p, k - 1)).truncate(k - 1);
      }
    }
    return sum;
  }
}
