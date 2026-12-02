package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172597 Number of 6*n X n 0..1 arrays with row sums 2 and column sums 12.
 * @author Gregory Morse
 */
public class A172597 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172597() {
    super(1, 1, n -> 6 * n, n -> n, n -> 2, n -> 12);
  }
}
