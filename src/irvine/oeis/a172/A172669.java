package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172669 Number of 3*n X n 0..2 arrays with row sums 3 and column sums 9.
 * @author Gregory Morse
 */
public class A172669 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172669() {
    super(1, 2, n -> 3 * n, n -> n, n -> 3, n -> 9);
  }
}
