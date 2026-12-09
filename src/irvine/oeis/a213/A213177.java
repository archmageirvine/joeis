package irvine.oeis.a213;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A213177 Number T(n,k) of parts in all partitions of n with largest multiplicity k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A213177 extends LambdaTriangle {

  /** Construct the sequence. */
  public A213177() {
    this(new BoundedPartitionPartTotals());
  }

  private A213177(final BoundedPartitionPartTotals totals) {
    super(0, totals::exactly);
  }
}
