package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193919 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers), and q(n,x)=(x+1)^n.
 * @author Gregory Morse
 */
public class A193919 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193919() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Binomial.binomial(n, k));
  }
}
