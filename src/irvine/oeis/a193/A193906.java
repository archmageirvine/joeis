package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193906 Triangular array:  the self-fusion of (p(n,x)), where p(n,x)=sum{F(k+2)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A193906 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193906() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 2));
  }
}
