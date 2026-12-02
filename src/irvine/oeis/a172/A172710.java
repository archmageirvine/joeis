package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172710 Number of 7*n X 2*n 0..2 arrays with row sums 2 and column sums 7.
 * @author Gregory Morse
 */
public class A172710 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172710() {
    super(1, 2, n -> 7 * n, n -> 2 * n, n -> 2, n -> 7);
  }
}
