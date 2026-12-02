package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172707 Number of 7*n X n 0..2 arrays with row sums 2 and column sums 14.
 * @author Gregory Morse
 */
public class A172707 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172707() {
    super(1, 2, n -> 7 * n, n -> n, n -> 2, n -> 14);
  }
}
