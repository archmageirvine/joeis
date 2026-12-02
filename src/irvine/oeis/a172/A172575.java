package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172575 Number of 4*n X n 0..1 arrays with row sums 3 and column sums 12.
 * @author Gregory Morse
 */
public class A172575 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172575() {
    super(1, 1, n -> 4 * n, n -> n, n -> 3, n -> 12);
  }
}
