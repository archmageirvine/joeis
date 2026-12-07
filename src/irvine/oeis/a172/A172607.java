package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172607 Number of 7*n X 3*n 0..1 arrays with row sums 3 and column sums 7.
 * @author Gregory Morse
 */
public class A172607 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172607() {
    super(1, 1, n -> 7 * n, n -> 3 * n, n -> 3, n -> 7);
  }
}
