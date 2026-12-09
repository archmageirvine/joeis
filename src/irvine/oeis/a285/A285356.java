package irvine.oeis.a285;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.FilterNumberSequence;

/**
 * A285356 Numbers n such that the entries in the n-th row of the irregular triangle A237591 are in nonincreasing order.
 * order.
 * @author Gregory Morse
 */
public class A285356 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A285356() {
    super(1, n -> ConsecutivePartitionRows.nonincreasing(n));
  }
}
