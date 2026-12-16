package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193965 Triangular array:  the self-fusion of (p(n,x)), where p(n,x)=sum{L(k+1)*x^(n-k) : 0&lt;=k&lt;=n}, where L=A000032 (Lucas numbers).
 * @author Gregory Morse
 */
public class A193965 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193965() {
    super((n, k) -> Functions.LUCAS.z(n - k + 1));
  }
}
