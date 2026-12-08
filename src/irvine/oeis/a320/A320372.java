package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320372 Number of parts in all partitions of n with largest multiplicity two.
 * @author Gregory Morse
 */
public class A320372 extends LambdaSequence {

  /** Construct the sequence. */
  public A320372() {
    this(new BoundedPartitionPartTotals());
  }

  private A320372(final BoundedPartitionPartTotals totals) {
    super(2, n -> totals.exactly(Math.toIntExact(n), 2));
  }
}
