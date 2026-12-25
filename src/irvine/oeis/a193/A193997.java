package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A193997 Triangular array:  the fission of (p(n,x)) by (q(n,x)), where p(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers) and q(n,x)=(x+1)^n.
 * @author Gregory Morse
 */
public class A193997 extends PolynomialFission {

  /** Construct the sequence. */
  public A193997() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Binomial.binomial(n, k));
  }
}
