package irvine.oeis.a251;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A251973 Number of (n+1)X(7+1) 0..3 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * column.
 * @author Gregory Morse
 */
public class A251973 extends LambdaSequence {

  /** Construct the sequence. */
  public A251973() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 1, 8, 2, 3));
  }
}
