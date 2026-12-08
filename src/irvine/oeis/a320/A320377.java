package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320377 Number of parts in all partitions of n with largest multiplicity seven.
 * @author Gregory Morse
 */
public class A320377 extends LambdaSequence {

  /** Construct the sequence. */
  public A320377() {
    this(new BoundedPartitionPartTotals());
  }

  private A320377(final BoundedPartitionPartTotals totals) {
    super(7, n -> totals.exactly(Math.toIntExact(n), 7));
  }
}
