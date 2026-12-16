package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193949 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers), and q(n,x)=sum{(k+1)(n+1)*x^(n-k) : 0&lt;=k&lt;=n}.
 * @author Gregory Morse
 */
public class A193949 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193949() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Z.valueOf(n - k + 1).multiply(n + 1));
  }
}
