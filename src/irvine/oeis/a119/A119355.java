package irvine.oeis.a119;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A119355 Triangle generated from binomial transforms of (1; 2, 3; 3, 4, 5; ...).
 * @author Gregory Morse
 */
public class A119355 extends LambdaTriangle {

  /** Construct the sequence. */
  public A119355() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(0, n - k, j -> Binomial.binomial(k - 1L, j).multiply(n + 1L - k + j)));
  }
}
