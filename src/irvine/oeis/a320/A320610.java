package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320610 Number of parts in all partitions of n in which no part occurs more than seven times.
 * @author Gregory Morse
 */
public class A320610 extends LambdaSequence {

  /** Construct the sequence. */
  public A320610() {
    this(new BoundedPartitionPartTotals());
  }

  private A320610(final BoundedPartitionPartTotals totals) {
    super(1, n -> totals.atMost(Math.toIntExact(n), 7));
  }
}
