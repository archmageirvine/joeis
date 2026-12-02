package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172543 Number of n X n 0..1 arrays with row sums 15 and column sums 15.
 * @author Gregory Morse
 */
public class A172543 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172543() {
    super(1, 1, n -> n, n -> n, n -> 15, n -> 15);
  }
}
