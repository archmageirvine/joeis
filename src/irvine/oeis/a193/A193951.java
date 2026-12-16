package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193951 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x)=sum{(k+1)(n+1)*x^(n-k) : 0&lt;=k&lt;=n} and q(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A193951 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193951() {
    super((n, k) -> Z.valueOf(n - k + 1).multiply(n + 1), (n, k) -> Functions.FIBONACCI.z(n - k + 1));
  }
}
