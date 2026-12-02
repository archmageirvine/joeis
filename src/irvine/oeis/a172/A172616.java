package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172616 Number of 9*n X 2*n 0..1 arrays with row sums 2 and column sums 9.
 * @author Gregory Morse
 */
public class A172616 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172616() {
    super(1, 1, n -> 9 * n, n -> 2 * n, n -> 2, n -> 9);
  }
}
