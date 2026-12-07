package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172617 Number of 9*n X 9 0..1 arrays with row sums 2 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172617 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172617() {
    super(1, 1, n -> 9 * n, n -> 9, n -> 2, n -> 2 * n);
  }
}
