package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172564 Number of 3*n X n 0..1 arrays with row sums 8 and column sums 24.
 * @author Gregory Morse
 */
public class A172564 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172564() {
    super(1, 1, n -> 3 * n, n -> n, n -> 8, n -> 24);
  }
}
