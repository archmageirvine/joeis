package irvine.oeis.a285;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.FilterNumberSequence;

/**
 * A285426 Numbers n such that at least two consecutive elements of the n-th row of A237591 are in increasing order.
 * @author Gregory Morse
 */
public class A285426 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A285426() {
    super(1, n -> !ConsecutivePartitionRows.nonincreasing(n));
  }
}
