package irvine.oeis.a364;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.LambdaSequence;

/**
 * A364245 Number of parts in all partitions of 2n into parts with multiplicity &lt;= n.
 * @author Gregory Morse
 */
public class A364245 extends LambdaSequence {

  /** Construct the sequence. */
  public A364245() {
    this(new BoundedPartitionPartTotals());
  }

  private A364245(final BoundedPartitionPartTotals totals) {
    super(0, n -> totals.atMost(Math.toIntExact(2 * n), Math.toIntExact(n)));
  }
}
