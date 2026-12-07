package irvine.oeis.a369;

import irvine.math.MemoryFunctionInt2;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A369311 Square array A(n, k), n &gt;= 0, k &gt; 0, read by upwards antidiagonals: P(A(n, k)) is the remainder of the polynomial long division of P(n) by P(k) (where P(m) denotes the polynomial over GF(2) whose coefficients are encoded in the binary expansion of the nonnegative integer m).
 * the polynomial long division of P(n) by P(k) (where P(m) denotes the polynomial over GF(2) whose coefficients are
 * encoded in the binary expansion of the nonnegative integer m).
 * @author Gregory Morse
 */
public class A369311 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A369311() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        final Z r = Z.valueOf(n);
        final Z c = Z.valueOf(k);
        return BinaryPolynomial.divideAndRemainder(c, r.add(1))[1];
      }
    });
  }
}
