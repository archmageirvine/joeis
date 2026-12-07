package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172562 Number of 3*n X n 0..1 arrays with row sums 2 and column sums 6.
 * @author Gregory Morse
 */
public class A172562 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172562() {
    super(1, 1, n -> 3 * n, n -> n, n -> 2, n -> 6);
  }
}
