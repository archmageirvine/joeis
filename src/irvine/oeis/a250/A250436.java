package irvine.oeis.a250;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A250436 Number of (n+1)X(n+1) 0..2 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * column.
 * @author Gregory Morse
 */
public class A250436 extends LambdaSequence {

  /** Construct the sequence. */
  public A250436() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 1, Math.toIntExact(n) + 1, 2, 2));
  }
}
