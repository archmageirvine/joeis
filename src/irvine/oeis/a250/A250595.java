package irvine.oeis.a250;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A250595 Number of (n+2)X(2+2) 0..2 arrays with nondecreasing sum of every three consecutive values in every row and column.
 * and column.
 * @author Gregory Morse
 */
public class A250595 extends LambdaSequence {

  /** Construct the sequence. */
  public A250595() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 2, 4, 3, 2));
  }
}
