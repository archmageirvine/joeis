package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172583 Number of 4*n X 16 0..1 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172583 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172583() {
    super(1, 1, n -> 4 * n, n -> 16, n -> 4, n -> n);
  }
}
