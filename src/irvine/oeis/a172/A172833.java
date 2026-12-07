package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172833 Number of 3*n X n 0..4 arrays with row sums 4 and column sums 12.
 * @author Gregory Morse
 */
public class A172833 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172833() {
    super(1, 4, n -> 3 * n, n -> n, n -> 4, n -> 12);
  }
}
