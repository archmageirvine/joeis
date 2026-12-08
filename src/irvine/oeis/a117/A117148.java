package irvine.oeis.a117;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A117148 Number of parts in all partitions of n in which no part occurs more than 3 times.
 * @author Gregory Morse
 */
public class A117148 extends LambdaSequence {

  /** Construct the sequence. */
  public A117148() {
    this(new BoundedPartitionPartTotals());
  }

  private A117148(final BoundedPartitionPartTotals totals) {
    super(1, n -> totals.atMost(Math.toIntExact(n), 3));
  }
}
