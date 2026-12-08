package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320609 Number of parts in all partitions of n in which no part occurs more than six times.
 * @author Gregory Morse
 */
public class A320609 extends LambdaSequence {

  /** Construct the sequence. */
  public A320609() {
    this(new BoundedPartitionPartTotals());
  }

  private A320609(final BoundedPartitionPartTotals totals) {
    super(1, n -> totals.atMost(Math.toIntExact(n), 6));
  }
}
