package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172578 Number of 4*n X n 0..1 arrays with row sums 4 and column sums 16.
 * @author Gregory Morse
 */
public class A172578 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172578() {
    super(1, 1, n -> 4 * n, n -> n, n -> 4, n -> 16);
  }
}
