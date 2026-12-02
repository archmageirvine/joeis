package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172563 Number of 3*n X n 0..1 arrays with row sums 3 and column sums 9.
 * @author Gregory Morse
 */
public class A172563 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172563() {
    super(1, 1, n -> 3 * n, n -> n, n -> 3, n -> 9);
  }
}
