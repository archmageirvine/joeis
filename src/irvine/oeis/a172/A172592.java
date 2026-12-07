package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172592 Number of 5*n X 2*n 0..1 arrays with row sums 4 and column sums 10.
 * @author Gregory Morse
 */
public class A172592 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172592() {
    super(1, 1, n -> 5 * n, n -> 2 * n, n -> 4, n -> 10);
  }
}
