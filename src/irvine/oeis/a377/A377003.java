package irvine.oeis.a377;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RowMultisetMatrix;

/**
 * A377003 Number of inequivalent 2*n X 6 binary arrays with row sums 3 and column sums n up to row and column permutations.
 * permutations.
 * @author Gregory Morse
 */
public class A377003 extends LambdaSequence {

  /** Construct the sequence. */
  public A377003() {
    super(0, RowMultisetMatrix.column(3, true));
  }
}
