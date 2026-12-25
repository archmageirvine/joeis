package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.triangle.ObverseLinearPolynomialTriangle;

/**
 * A375042 Irregular triangular array T; row n shows the coefficients of the (n-1)-st polynomial in the obverse convolution s(x)**t(x), where s(x) = n^2 x and t(x) = 2x+1. See Comments.
 * @author Gregory Morse
 */
public class A375042 extends ObverseLinearPolynomialTriangle {
  /** Construct the sequence. */
  public A375042() {
    super(n -> linear(Z.ZERO, Z.valueOf((long) n * n)), n -> linear(Z.ONE, Z.TWO));
  }
}
