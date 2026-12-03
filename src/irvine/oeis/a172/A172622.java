package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172622 Number of n X n 0..2 arrays with row sums 4 and column sums 4.
 * @author Gregory Morse
 */
public class A172622 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172622() {
    super(1, 2, n -> n, n -> n, n -> 4, n -> 4);
  }
}
