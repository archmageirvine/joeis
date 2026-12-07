package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172550 Number of 2*n X n 0..1 arrays with row sums 9 and column sums 18.
 * @author Gregory Morse
 */
public class A172550 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172550() {
    super(1, 1, n -> 2 * n, n -> n, n -> 9, n -> 18);
  }
}
