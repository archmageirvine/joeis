package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172573 Number of 3*n X 2*n 0..1 arrays with row sums 4 and column sums 6.
 * @author Gregory Morse
 */
public class A172573 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172573() {
    super(1, 1, n -> 3 * n, n -> 2 * n, n -> 4, n -> 6);
  }
}
