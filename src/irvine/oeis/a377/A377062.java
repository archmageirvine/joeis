package irvine.oeis.a377;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RowMultisetMatrix;

/**
 * A377062 Number of inequivalent n X 4 nonnegative integer arrays with row sums 4 and column sums n up to permutations of rows and columns.
 * permutations of rows and columns.
 * @author Gregory Morse
 */
public class A377062 extends LambdaSequence {

  /** Construct the sequence. */
  public A377062() {
    super(0, RowMultisetMatrix.column(4, false));
  }
}
