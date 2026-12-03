package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172795 Number of 7*n X n 0..3 arrays with row sums 3 and column sums 21.
 * @author Gregory Morse
 */
public class A172795 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172795() {
    super(1, 3, n -> 7 * n, n -> n, n -> 3, n -> 21);
  }
}
