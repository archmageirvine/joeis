package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172568 Number of 3*n X 9 0..1 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172568 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172568() {
    super(1, 1, n -> 3 * n, n -> 9, n -> 3, n -> n);
  }
}
