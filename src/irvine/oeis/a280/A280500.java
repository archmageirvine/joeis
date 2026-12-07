package irvine.oeis.a280;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A280500 Square array for division in ring GF(2)[X]: A(r,c) = r/c, or 0 if c is not a divisor of r, where the binary expansion of each number defines the corresponding (0,1)-polynomial.
 * binary expansion of each number defines the corresponding (0,1)-polynomial.
 * @author Gregory Morse
 */
public class A280500 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A280500() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        final Z r = Z.valueOf(n);
        final Z c = Z.valueOf(k);
        return BinaryPolynomialTransforms.quotientIfExact(r, c);
      }
    });
  }
}
