package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172721 Number of 9*n X 9 0..2 arrays with row sums 2 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172721 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172721() {
    super(1, 2, n -> 9 * n, n -> 9, n -> 2, n -> 2 * n);
  }
}
