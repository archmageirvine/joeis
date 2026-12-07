package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172689 Number of 5*n X n 0..2 arrays with row sums 2 and column sums 10.
 * @author Gregory Morse
 */
public class A172689 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172689() {
    super(1, 2, n -> 5 * n, n -> n, n -> 2, n -> 10);
  }
}
