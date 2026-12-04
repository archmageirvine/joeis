package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A280499 Triangular table for division in ring GF(2)[X]: T(n,k) = n/k, or 0 if k is not a divisor of n, where the binary expansion of each number defines the corresponding (0,1)-polynomial.
 * binary expansion of each number defines the corresponding (0,1)-polynomial.
 * @author Gregory Morse
 */
public class A280499 extends BaseTriangle {

  /** Construct the sequence. */
  public A280499() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return BinaryPolynomialTransforms.quotientIfExact(Z.valueOf(n), Z.valueOf(k));
  }
}
