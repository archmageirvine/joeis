package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320375 Number of parts in all partitions of n with largest multiplicity five.
 * @author Gregory Morse
 */
public class A320375 extends LambdaSequence {

  /** Construct the sequence. */
  public A320375() {
    this(new BoundedPartitionPartTotals());
  }

  private A320375(final BoundedPartitionPartTotals totals) {
    super(5, n -> totals.exactly(Math.toIntExact(n), 5));
  }
}
