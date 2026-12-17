package irvine.oeis.a344;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A344098 a(n) = [x^n] Product_{k&gt;=1} (1 + x^k)^binomial(k+n-1,n-1).
 * @author Gregory Morse
 */
public class A344098 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A344098() {
    super((n, j, r) -> (r & 1) == 0 ? Binomial.binomial(j + n - 1, n - 1).negate() : Binomial.binomial(j + n - 1, n - 1));
  }
}
