package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.ObverseLinearPolynomialTriangle;

/**
 * A375047 Irregular triangular array T; row n shows the coefficients of the (n-1)-st polynomial in the obverse convolution s(x)**t(x), where s(x) = x+1 and t(x) = F(n) = n-th Fibonacci number. See Comments.
 * @author Gregory Morse
 */
public class A375047 extends ObverseLinearPolynomialTriangle {
  /** Construct the sequence. */
  public A375047() {
    super(n -> linear(Z.ONE, Z.ONE), n -> linear(Functions.FIBONACCI.z(n), Z.ZERO));
  }
}
