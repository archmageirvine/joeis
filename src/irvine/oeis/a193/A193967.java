package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193967 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x)=sum{L(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000032 (Lucas numbers), and q(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A193967 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193967() {
    super((n, k) -> Functions.LUCAS.z(n - k + 1), (n, k) -> Functions.FIBONACCI.z(n - k + 1));
  }
}
