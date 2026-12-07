package irvine.oeis.a106;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A106449 Square array (P(x) XOR P(y))/gcd(P(x),P(y)) where P(x) and P(y) are polynomials with coefficients in {0,1} given by the binary expansions of x and y, and all calculations are done in polynomial ring GF(2)[X], with the result converted back to a binary number, and then expressed in decimal. Array is symmetric, and is read by antidiagonals.
 * {0,1} given by the binary expansions of x and y, and all calculations are done in polynomial ring GF(2)[X], with
 * the result converted back to a binary number, and then expressed in decimal. Array is symmetric, and is read by
 * antidiagonals.
 * @author Gregory Morse
 */
public class A106449 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A106449() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        final Z r = Z.valueOf(n);
        final Z c = Z.valueOf(k);
        return BinaryPolynomial.divideAndRemainder(r.xor(c), BinaryPolynomial.gcd(r, c))[0];
      }
    });
  }
}
