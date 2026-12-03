package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172673 Number of 3*n X 9 0..2 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172673 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172673() {
    super(1, 2, n -> 3 * n, n -> 9, n -> 3, n -> n);
  }
}
