package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172614 Number of 9*n X n 0..1 arrays with row sums 2 and column sums 18.
 * @author Gregory Morse
 */
public class A172614 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172614() {
    super(1, 1, n -> 9 * n, n -> n, n -> 2, n -> 18);
  }
}
