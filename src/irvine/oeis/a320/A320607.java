package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320607 Number of parts in all partitions of n in which no part occurs more than four times.
 * @author Gregory Morse
 */
public class A320607 extends LambdaSequence {

  /** Construct the sequence. */
  public A320607() {
    this(new BoundedPartitionPartTotals());
  }

  private A320607(final BoundedPartitionPartTotals totals) {
    super(1, n -> totals.atMost(Math.toIntExact(n), 4));
  }
}
