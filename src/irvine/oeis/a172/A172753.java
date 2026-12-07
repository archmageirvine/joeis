package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172753 Number of 2*n X n 0..3 arrays with row sums 3 and column sums 6.
 * @author Gregory Morse
 */
public class A172753 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172753() {
    super(1, 3, n -> 2 * n, n -> n, n -> 3, n -> 6);
  }
}
