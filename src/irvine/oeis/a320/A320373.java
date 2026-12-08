package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320373 Number of parts in all partitions of n with largest multiplicity three.
 * @author Gregory Morse
 */
public class A320373 extends LambdaSequence {

  /** Construct the sequence. */
  public A320373() {
    this(new BoundedPartitionPartTotals());
  }

  private A320373(final BoundedPartitionPartTotals totals) {
    super(3, n -> totals.exactly(Math.toIntExact(n), 3));
  }
}
