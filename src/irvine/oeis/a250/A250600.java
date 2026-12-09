package irvine.oeis.a250;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A250600 Number of (n+2)X(7+2) 0..2 arrays with nondecreasing sum of every three consecutive values in every row and column.
 * and column.
 * @author Gregory Morse
 */
public class A250600 extends LambdaSequence {

  /** Construct the sequence. */
  public A250600() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 2, 9, 3, 2));
  }
}
