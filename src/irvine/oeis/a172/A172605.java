package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172605 Number of 7*n X 2*n 0..1 arrays with row sums 2 and column sums 7.
 * @author Gregory Morse
 */
public class A172605 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172605() {
    super(1, 1, n -> 7 * n, n -> 2 * n, n -> 2, n -> 7);
  }
}
