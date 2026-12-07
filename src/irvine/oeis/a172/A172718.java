package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172718 Number of 9*n X n 0..2 arrays with row sums 2 and column sums 18.
 * @author Gregory Morse
 */
public class A172718 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172718() {
    super(1, 2, n -> 9 * n, n -> n, n -> 2, n -> 18);
  }
}
