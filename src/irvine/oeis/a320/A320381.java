package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320381 Number of parts in all partitions of 2n with largest multiplicity n.
 * @author Gregory Morse
 */
public class A320381 extends LambdaSequence {

  /** Construct the sequence. */
  public A320381() {
    this(new BoundedPartitionPartTotals());
  }

  private A320381(final BoundedPartitionPartTotals totals) {
    super(0, n -> totals.exactly(Math.toIntExact(2 * n), Math.toIntExact(n)));
  }
}
