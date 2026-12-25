package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.triangle.ObverseLinearPolynomialTriangle;

/**
 * A375043 Irregular triangular array T; row n shows the coefficients of the (n-1)-st polynomial in the obverse convolution s(x)**t(x), where s(x) = n^2 x and t(x) = x+2. See Comments.
 * @author Gregory Morse
 */
public class A375043 extends ObverseLinearPolynomialTriangle {
  /** Construct the sequence. */
  public A375043() {
    super(n -> linear(Z.ZERO, Z.valueOf((long) n * n)), n -> linear(Z.TWO, Z.ONE));
  }
}
