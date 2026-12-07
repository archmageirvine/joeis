package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172587 Number of 5*n X n 0..1 arrays with row sums 3 and column sums 15.
 * @author Gregory Morse
 */
public class A172587 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172587() {
    super(1, 1, n -> 5 * n, n -> n, n -> 3, n -> 15);
  }
}
