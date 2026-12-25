package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.triangle.ObverseLinearPolynomialTriangle;

/**
 * A375045 Irregular triangular array T; row n shows the coefficients of the (n-1)-st polynomial in the obverse convolution s(x)**t(x), where s(x) = 2^n and t(x) = 2x+1. See Comments.
 * @author Gregory Morse
 */
public class A375045 extends ObverseLinearPolynomialTriangle {
  /** Construct the sequence. */
  public A375045() {
    super(n -> linear(Z.ONE.shiftLeft(n), Z.ZERO), n -> linear(Z.ONE, Z.TWO));
  }
}
