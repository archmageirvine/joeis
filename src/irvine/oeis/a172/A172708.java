package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172708 Number of 7*n X n 0..2 arrays with row sums 3 and column sums 21.
 * @author Gregory Morse
 */
public class A172708 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172708() {
    super(1, 2, n -> 7 * n, n -> n, n -> 3, n -> 21);
  }
}
