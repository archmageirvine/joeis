package irvine.oeis.a377;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RowMultisetMatrix;

/**
 * A377004 Number of inequivalent 2*n X 8 binary arrays with row sums 4 and column sums n up to row and column permutations.
 * permutations.
 * @author Gregory Morse
 */
public class A377004 extends LambdaSequence {

  /** Construct the sequence. */
  public A377004() {
    super(0, RowMultisetMatrix.column(4, true));
  }
}
