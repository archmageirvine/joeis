package irvine.oeis.a383;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A383073 a(n) = [x^n] Product_{k=1..n} (1 + x^k)^binomial(n,k).
 * @author Gregory Morse
 */
public class A383073 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A383073() {
    super((n, j, r) -> (r & 1) == 0 ? Binomial.binomial(n, j).negate() : Binomial.binomial(n, j));
  }
}
