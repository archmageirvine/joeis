package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172826 Number of 2*n X n 0..4 arrays with row sums 4 and column sums 8.
 * @author Gregory Morse
 */
public class A172826 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172826() {
    super(1, 4, n -> 2 * n, n -> n, n -> 4, n -> 8);
  }
}
