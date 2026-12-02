package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172577 Number of 4*n X n 0..1 arrays with row sums 6 and column sums 24.
 * @author Gregory Morse
 */
public class A172577 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172577() {
    super(1, 1, n -> 4 * n, n -> n, n -> 6, n -> 24);
  }
}
