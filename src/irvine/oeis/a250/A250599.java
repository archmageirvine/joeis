package irvine.oeis.a250;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A250599 Number of (n+2)X(6+2) 0..2 arrays with nondecreasing sum of every three consecutive values in every row and column.
 * and column.
 * @author Gregory Morse
 */
public class A250599 extends LambdaSequence {

  /** Construct the sequence. */
  public A250599() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 2, 8, 3, 2));
  }
}
