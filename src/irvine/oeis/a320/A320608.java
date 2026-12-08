package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320608 Number of parts in all partitions of n in which no part occurs more than five times.
 * @author Gregory Morse
 */
public class A320608 extends LambdaSequence {

  /** Construct the sequence. */
  public A320608() {
    this(new BoundedPartitionPartTotals());
  }

  private A320608(final BoundedPartitionPartTotals totals) {
    super(1, n -> totals.atMost(Math.toIntExact(n), 5));
  }
}
