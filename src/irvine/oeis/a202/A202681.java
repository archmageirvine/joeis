package irvine.oeis.a202;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A202681 Number of n X 3 0..3 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A202681 extends LambdaSequence {

  /** Construct the sequence. */
  public A202681() {
    super(1, EqualMarginMatrix.threeColumns(3));
  }
}
