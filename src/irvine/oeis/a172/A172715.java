package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172715 Number of 8*n X n 0..2 arrays with row sums 2 and column sums 16.
 * @author Gregory Morse
 */
public class A172715 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172715() {
    super(1, 2, n -> 8 * n, n -> n, n -> 2, n -> 16);
  }
}
