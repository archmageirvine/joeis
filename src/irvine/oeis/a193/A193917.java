package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193917 Triangular array:  the self-fusion of (p(n,x)), where p(n,x)=sum{F(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where F=A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A193917 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193917() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1));
  }
}
