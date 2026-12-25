package irvine.oeis.a381;

import irvine.math.polynomial.HermitePolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A381524 Smallest exponent of x of maximal coefficient (ignoring signs) in Hermite polynomial of order n.
 * @author Gregory Morse
 */
public class A381524 extends Sequence0 {
  private final HermitePolynomials mPolynomials = new HermitePolynomials();

  private int mN = -1;

  @Override
  public Z next() {
    final Polynomial<Z> source = mPolynomials.getValue(++mN);
    Z best = Z.NEG_ONE;
    int exponent = 0;
    for (int k = 0; k <= mN; ++k) {
      final Z term = source.coeff(k).abs();
      if (term.compareTo(best) > 0) {
        best = term;
        exponent = k;
      }
    }
    return Z.valueOf(exponent);
  }
}
