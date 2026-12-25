package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A194007 Triangular array:  the fission of (p(n,x)) by (q(n,x)), where p(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers) and q(n,x)=x*q(n-1,x)+n+1, with q(0,x)=1.
 * @author Gregory Morse
 */
public class A194007 extends PolynomialFission {

  /** Construct the sequence. */
  public A194007() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Z.valueOf(n - k + 1L));
  }
}
