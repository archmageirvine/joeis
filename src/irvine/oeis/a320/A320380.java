package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320380 Number of parts in all partitions of n with largest multiplicity ten.
 * @author Gregory Morse
 */
public class A320380 extends LambdaSequence {

  /** Construct the sequence. */
  public A320380() {
    this(new BoundedPartitionPartTotals());
  }

  private A320380(final BoundedPartitionPartTotals totals) {
    super(10, n -> totals.exactly(Math.toIntExact(n), 10));
  }
}
