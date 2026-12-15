package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193919
 * @author Gregory Morse
 */
public class A193919 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193919() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Binomial.binomial(n, k));
  }
}
