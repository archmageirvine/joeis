package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.triangle.ObverseLinearPolynomialTriangle;

/**
 * A375044 Irregular triangular array T; row n shows the coefficients of the (n-1)-st polynomial in the obverse convolution s(x)**t(x), where s(x) = 2^n x and t(x) = x+1. See Comments.
 * @author Gregory Morse
 */
public class A375044 extends ObverseLinearPolynomialTriangle {
  /** Construct the sequence. */
  public A375044() {
    super(n -> linear(Z.ZERO, Z.ONE.shiftLeft(n)), n -> linear(Z.ONE, Z.ONE));
  }
}
