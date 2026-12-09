package irvine.oeis.a377;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RowMultisetMatrix;

/**
 * A377061 Number of inequivalent n X 3 nonnegative integer arrays with row sums 3 and column sums n up to permutations of rows and columns.
 * permutations of rows and columns.
 * @author Gregory Morse
 */
public class A377061 extends LambdaSequence {

  /** Construct the sequence. */
  public A377061() {
    super(0, RowMultisetMatrix.column(3, false));
  }
}
