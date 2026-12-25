package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A194009 Triangular array:  the fission of (p(n,x)) by (q(n,x)), where p(n,x)=x*p(n-1,x)+n+1 with p(0,x)=1, and q(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A194009 extends PolynomialFission {

  /** Construct the sequence. */
  public A194009() {
    super((n, k) -> Z.valueOf(n - k + 1L), (n, k) -> Functions.FIBONACCI.z(n - k + 1));
  }
}
