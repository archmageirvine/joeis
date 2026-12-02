package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172651 Number of 2*n X n 0..2 arrays with row sums 2 and column sums 4.
 * @author Gregory Morse
 */
public class A172651 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172651() {
    super(1, 2, n -> 2 * n, n -> n, n -> 2, n -> 4);
  }
}
