package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172567 Number of 3*n X n 0..1 arrays with row sums 4 and column sums 12.
 * @author Gregory Morse
 */
public class A172567 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172567() {
    super(1, 1, n -> 3 * n, n -> n, n -> 4, n -> 12);
  }
}
