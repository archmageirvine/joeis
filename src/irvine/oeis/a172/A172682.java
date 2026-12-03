package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172682 Number of 4*n X 12 0..2 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172682 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172682() {
    super(1, 2, n -> 4 * n, n -> 12, n -> 3, n -> n);
  }
}
