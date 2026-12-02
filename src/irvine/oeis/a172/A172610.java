package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172610 Number of 8*n X n 0..1 arrays with row sums 2 and column sums 16.
 * @author Gregory Morse
 */
public class A172610 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172610() {
    super(1, 1, n -> 8 * n, n -> n, n -> 2, n -> 16);
  }
}
