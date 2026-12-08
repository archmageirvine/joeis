package irvine.oeis.a134;

import irvine.oeis.SmallMarginMatrix;

/**
 * A134648 Number of 2n X n (0,1)-matrices with row sums 2 and column sums 4.
 * @author Gregory Morse
 */
public class A134648 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A134648() {
    super(1, 1, n -> 2 * n, n -> n, n -> 2, n -> 4);
  }
}
