package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193969 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x) = Sum_{k=0..n} F(k+1)*x^(n-k), where F=A000045 (Fibonacci numbers) and q(n,x) = Sum_{k=0..n} L(k+1)*x^(n-k), where L=A000032 (Lucas numbers).
 * @author Gregory Morse
 */
public class A193969 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193969() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Functions.LUCAS.z(n - k + 1));
  }
}
