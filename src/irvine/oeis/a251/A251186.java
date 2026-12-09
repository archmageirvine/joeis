package irvine.oeis.a251;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneWindowSumArrays;

/**
 * A251186 Number of (n+2)X(n+2) 0..1 arrays with nondecreasing sum of every three consecutive values in every row and column.
 * and column.
 * @author Gregory Morse
 */
public class A251186 extends LambdaSequence {

  /** Construct the sequence. */
  public A251186() {
    super(1, n -> MonotoneWindowSumArrays.count(Math.toIntExact(n) + 2, Math.toIntExact(n) + 2, 3, 1));
  }
}
