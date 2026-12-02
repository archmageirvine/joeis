package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172596 Number of 5*n X 4*n 0..1 arrays with row sums 4 and column sums 5.
 * @author Gregory Morse
 */
public class A172596 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172596() {
    super(1, 1, n -> 5 * n, n -> 4 * n, n -> 4, n -> 5);
  }
}
