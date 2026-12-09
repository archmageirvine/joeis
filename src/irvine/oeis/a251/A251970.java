package irvine.oeis.a251;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A251970 Number of (n+1)X(4+1) 0..3 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * column.
 * @author Gregory Morse
 */
public class A251970 extends LambdaSequence {

  /** Construct the sequence. */
  public A251970() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 1, 5, 2, 3));
  }
}
