package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172683 Number of 4*n X 16 0..2 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172683 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172683() {
    super(1, 2, n -> 4 * n, n -> 16, n -> 4, n -> n);
  }
}
