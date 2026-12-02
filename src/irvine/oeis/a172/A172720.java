package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172720 Number of 9*n X 2*n 0..2 arrays with row sums 2 and column sums 9.
 * @author Gregory Morse
 */
public class A172720 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172720() {
    super(1, 2, n -> 9 * n, n -> 2 * n, n -> 2, n -> 9);
  }
}
