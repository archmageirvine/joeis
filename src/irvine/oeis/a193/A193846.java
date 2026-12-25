package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A193846 Triangular array: the fission of ((x+2)^n) by ((x+1)^n).
 * @author Gregory Morse
 */
public class A193846 extends PolynomialFission {

  /** Construct the sequence. */
  public A193846() {
    super((n, k) -> Binomial.binomial(n, k).shiftLeft(n - k), (n, k) -> Binomial.binomial(n, k));
  }
}
