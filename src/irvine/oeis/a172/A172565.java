package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172565 Number of 3*n X n 0..1 arrays with row sums 7 and column sums 21.
 * @author Gregory Morse
 */
public class A172565 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172565() {
    super(1, 1, n -> 3 * n, n -> n, n -> 7, n -> 21);
  }
}
