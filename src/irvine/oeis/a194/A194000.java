package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A194000 Triangular array:  the self-fission of (p(n,x)), where sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A194000 extends PolynomialFission {

  /** Construct the sequence. */
  public A194000() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1));
  }
}
