package irvine.oeis.a059;

import java.util.Iterator;

import irvine.math.polynomial.IrreduciblePolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A059478 Arrange irreducible polynomials over GF(2) in lexicographic order and write down the order of each polynomial.
 * @author Sean A. Irvine
 */
public class A059478 extends Sequence1 {

  private final Iterator<Polynomial<Z>> mPolys = IrreduciblePolynomials.iterator();

  @Override
  public Z next() {
    final Polynomial<Z> poly = mPolys.next();
    return poly.degree() <= 1 ? Z.ONE : Z.valueOf(IrreduciblePolynomials.exponent(poly));
  }
}
