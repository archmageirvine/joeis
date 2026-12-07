package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172551 Number of 2*n X n 0..1 arrays with row sums 8 and column sums 16.
 * @author Gregory Morse
 */
public class A172551 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172551() {
    super(1, 1, n -> 2 * n, n -> n, n -> 8, n -> 16);
  }
}
