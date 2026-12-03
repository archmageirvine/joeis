package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172782 Number of 5*n X n 0..3 arrays with row sums 4 and column sums 20.
 * @author Gregory Morse
 */
public class A172782 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172782() {
    super(1, 3, n -> 5 * n, n -> n, n -> 4, n -> 20);
  }
}
