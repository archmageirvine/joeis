package irvine.oeis.a304;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A304635 Triangle T(n,j) read by rows: the number of j-faces in the hypersimplicial decomposition of the unit cube of n dimensions.
 * @author Gregory Morse
 */
public class A304635 extends LambdaTriangle {

  /** Construct the sequence. */
  public A304635() {
    super(1, 1, 1, (n, k) -> Binomial.binomial(n + 1L, k + 1).multiply(k).multiply(n + k + 2L)
      .shiftLeft(n - k).divide(2L * (n + 1)));
  }
}
