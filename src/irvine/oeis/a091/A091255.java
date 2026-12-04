package irvine.oeis.a091;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A091255 Square array computed from gcd(P(x),P(y)) where P(x) and P(y) are polynomials with coefficients in {0,1} given by the binary expansions of x and y, and the polynomial calculation is done over GF(2), with the result converted back to a binary number, and then expressed in decimal.  Array is symmetric, and is read by falling antidiagonals.
 * given by the binary expansions of x and y, and the polynomial calculation is done over GF(2), with the result
 * converted back to a binary number, and then expressed in decimal.  Array is symmetric, and is read by falling
 * antidiagonals.
 * @author Gregory Morse
 */
public class A091255 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A091255() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        final Z r = Z.valueOf(n);
        final Z c = Z.valueOf(k);
        return BinaryPolynomial.gcd(r, c);
      }
    });
  }
}
