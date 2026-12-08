package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320611 Number of parts in all partitions of n in which no part occurs more than eight times.
 * @author Gregory Morse
 */
public class A320611 extends LambdaSequence {

  /** Construct the sequence. */
  public A320611() {
    this(new BoundedPartitionPartTotals());
  }

  private A320611(final BoundedPartitionPartTotals totals) {
    super(1, n -> totals.atMost(Math.toIntExact(n), 8));
  }
}
