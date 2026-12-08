package irvine.oeis.a185;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A185350 Number of parts in all partitions of n in which no part occurs more than twice.
 * @author Gregory Morse
 */
public class A185350 extends LambdaSequence {

  /** Construct the sequence. */
  public A185350() {
    this(new BoundedPartitionPartTotals());
  }

  private A185350(final BoundedPartitionPartTotals totals) {
    super(0, n -> totals.atMost(Math.toIntExact(n), 2));
  }
}
