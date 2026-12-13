package irvine.oeis.a058;

import irvine.math.group.GaloisField;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;

/**
 * A058948 Coefficients of monic irreducible polynomials over GF(4) listed in lexicographic order.
 * @author Gregory Morse
 */
public class A058948 extends A058944 {

  private static final class Field4 extends GaloisField {
    private Field4() {
      super(Z.TWO, 2);
    }

    @Override
    public Z add(final Z a, final Z b) {
      return a.xor(b);
    }

    @Override
    public Z multiply(final Z a, final Z b) {
      // Use GF(2)[x] modulo x^2+x+1.
      return BinaryPolynomial.divideAndRemainder(BinaryPolynomial.multiply(a, b), Z.SEVEN)[1];
    }

    @Override
    public Z negate(final Z a) {
      return a;
    }

    @Override
    public Z subtract(final Z a, final Z b) {
      return add(a, b);
    }

    @Override
    public Z divide(final Z a, final Z b) {
      // Use extension-field multiplication, not integer multiplication mod 4.
      return multiply(a, inverse(b));
    }
  }

  /** Construct the sequence. */
  public A058948() {
    super(new Field4());
  }
}
