package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A327809 Regular triangle, coefficients of the polynomial P(n)(x) = (-1)^(n+1)*(2*n+1)*binomial(2*n, n)*Sum_{i=0..n} x^i*binomial(n, i)/(n+i+1).
 * @author Gregory Morse
 */
public class A327809 extends LambdaTriangle {

  /** Construct the sequence. */
  public A327809() {
    super(0, (n, k) -> Functions.BINOMIAL.z(2L * n, n).multiply(2L * n + 1).multiply(Functions.BINOMIAL.z(n, k))
      .divide(n + k + 1).multiply((n & 1) == 0 ? -1 : 1));
  }
}
