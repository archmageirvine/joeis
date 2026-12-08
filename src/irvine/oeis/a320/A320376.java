package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320376 Number of parts in all partitions of n with largest multiplicity six.
 * @author Gregory Morse
 */
public class A320376 extends LambdaSequence {

  /** Construct the sequence. */
  public A320376() {
    this(new BoundedPartitionPartTotals());
  }

  private A320376(final BoundedPartitionPartTotals totals) {
    super(6, n -> totals.exactly(Math.toIntExact(n), 6));
  }
}
