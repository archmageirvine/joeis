package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172598 Number of 6*n X n 0..1 arrays with row sums 3 and column sums 18.
 * @author Gregory Morse
 */
public class A172598 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172598() {
    super(1, 1, n -> 6 * n, n -> n, n -> 3, n -> 18);
  }
}
