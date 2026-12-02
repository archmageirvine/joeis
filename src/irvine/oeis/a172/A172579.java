package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172579 Number of 4*n X n 0..1 arrays with row sums 2 and column sums 8.
 * @author Gregory Morse
 */
public class A172579 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172579() {
    super(1, 1, n -> 4 * n, n -> n, n -> 2, n -> 8);
  }
}
