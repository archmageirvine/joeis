package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172716 Number of 8*n X 16 0..2 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172716 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172716() {
    super(1, 2, n -> 8 * n, n -> 16, n -> 2, n -> n);
  }
}
