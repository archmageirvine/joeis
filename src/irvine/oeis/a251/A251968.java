package irvine.oeis.a251;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A251968 Number of (n+1) X (n+1) 0..3 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * and column.
 * @author Gregory Morse
 */
public class A251968 extends LambdaSequence {

  /** Construct the sequence. */
  public A251968() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 1, Math.toIntExact(n) + 1, 2, 3));
  }
}
