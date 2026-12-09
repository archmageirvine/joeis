package irvine.oeis.a251;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A251971 Number of (n+1)X(5+1) 0..3 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * column.
 * @author Gregory Morse
 */
public class A251971 extends LambdaSequence {

  /** Construct the sequence. */
  public A251971() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 1, 6, 2, 3));
  }
}
