package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193921 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers), and q(n,x)=x^n+x^(n-1)+...+x+1.
 * @author Gregory Morse
 */
public class A193921 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193921() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Z.ONE);
  }
}
