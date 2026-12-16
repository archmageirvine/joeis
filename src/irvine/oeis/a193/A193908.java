package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193908 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x)=sum{F(k+2)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers), and q(n,x)=2x*q(n-1,x)+1 with q(0,x)=1.
 * @author Gregory Morse
 */
public class A193908 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193908() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 2), (n, k) -> Z.ONE.shiftLeft(k));
  }
}
