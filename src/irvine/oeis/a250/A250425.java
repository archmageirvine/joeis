package irvine.oeis.a250;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A250425 Number of (n+1) X (n+1) 0..1 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * and column.
 * @author Gregory Morse
 */
public class A250425 extends LambdaSequence {

  /** Construct the sequence. */
  public A250425() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 1, Math.toIntExact(n) + 1, 2, 1));
  }
}
