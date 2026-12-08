package irvine.oeis.a320;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A320379 Number of parts in all partitions of n with largest multiplicity nine.
 * @author Gregory Morse
 */
public class A320379 extends LambdaSequence {

  /** Construct the sequence. */
  public A320379() {
    this(new BoundedPartitionPartTotals());
  }

  private A320379(final BoundedPartitionPartTotals totals) {
    super(9, n -> totals.exactly(Math.toIntExact(n), 9));
  }
}
