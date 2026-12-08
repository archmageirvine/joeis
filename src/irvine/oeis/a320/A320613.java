package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320613 Number of parts in all partitions of n in which no part occurs more than ten times.
 * @author Gregory Morse
 */
public class A320613 extends LambdaSequence {

  /** Construct the sequence. */
  public A320613() {
    this(new BoundedPartitionPartTotals());
  }

  private A320613(final BoundedPartitionPartTotals totals) {
    super(1, n -> totals.atMost(Math.toIntExact(n), 10));
  }
}
