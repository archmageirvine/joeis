package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.ObverseLinearPolynomialTriangle;

/**
 * A375048 Irregular triangular array T; row n shows the coefficients of the (n-1)-st polynomial in the obverse convolution s(x)**t(x), where s(x) = x+F(n) and t(x) = F(n), where F(n) = n-th Fibonacci number (A000045). See Comments.
 * @author Gregory Morse
 */
public class A375048 extends ObverseLinearPolynomialTriangle {
  /** Construct the sequence. */
  public A375048() {
    super(n -> linear(Functions.FIBONACCI.z(n), Z.ONE), n -> linear(Functions.FIBONACCI.z(n), Z.ZERO));
  }
}
