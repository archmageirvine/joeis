package irvine.oeis.a203;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A203559 Number of nX3 0..2 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A203559 extends LambdaSequence {

  /** Construct the sequence. */
  public A203559() {
    super(1, EqualMarginMatrix.threeColumns(2));
  }
}
