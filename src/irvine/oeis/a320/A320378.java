package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320378 Number of parts in all partitions of n with largest multiplicity eight.
 * @author Gregory Morse
 */
public class A320378 extends LambdaSequence {

  /** Construct the sequence. */
  public A320378() {
    this(new BoundedPartitionPartTotals());
  }

  private A320378(final BoundedPartitionPartTotals totals) {
    super(8, n -> totals.exactly(Math.toIntExact(n), 8));
  }
}
