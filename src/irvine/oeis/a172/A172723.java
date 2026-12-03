package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172723 Number of n X n 0..3 arrays with row sums 4 and column sums 4.
 * @author Gregory Morse
 */
public class A172723 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172723() {
    super(1, 3, n -> n, n -> n, n -> 4, n -> 4);
  }
}
