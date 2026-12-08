package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320374 Number of parts in all partitions of n with largest multiplicity four.
 * @author Gregory Morse
 */
public class A320374 extends LambdaSequence {

  /** Construct the sequence. */
  public A320374() {
    this(new BoundedPartitionPartTotals());
  }

  private A320374(final BoundedPartitionPartTotals totals) {
    super(4, n -> totals.exactly(Math.toIntExact(n), 4));
  }
}
