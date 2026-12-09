package irvine.oeis.a251;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A251972 Number of (n+1) X (6+1) 0..3 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * and column.
 * @author Gregory Morse
 */
public class A251972 extends LambdaSequence {

  /** Construct the sequence. */
  public A251972() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 1, 7, 2, 3));
  }
}
