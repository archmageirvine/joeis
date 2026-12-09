package irvine.oeis.a250;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A250860 Number of (n+2)X(n+2) 0..3 arrays with nondecreasing sum of every three consecutive values in every row and column.
 * and column.
 * @author Gregory Morse
 */
public class A250860 extends LambdaSequence {

  /** Construct the sequence. */
  public A250860() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 2, Math.toIntExact(n) + 2, 3, 3));
  }
}
