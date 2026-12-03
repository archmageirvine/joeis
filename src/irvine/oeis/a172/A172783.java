package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172783 Number of 5*n X n 0..3 arrays with row sums 3 and column sums 15.
 * @author Gregory Morse
 */
public class A172783 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172783() {
    super(1, 3, n -> 5 * n, n -> n, n -> 3, n -> 15);
  }
}
