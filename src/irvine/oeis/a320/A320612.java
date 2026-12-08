package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320612 Number of parts in all partitions of n in which no part occurs more than nine times.
 * @author Gregory Morse
 */
public class A320612 extends LambdaSequence {

  /** Construct the sequence. */
  public A320612() {
    this(new BoundedPartitionPartTotals());
  }

  private A320612(final BoundedPartitionPartTotals totals) {
    super(1, n -> totals.atMost(Math.toIntExact(n), 9));
  }
}
