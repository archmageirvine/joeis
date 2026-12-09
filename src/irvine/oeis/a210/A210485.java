package irvine.oeis.a210;

import irvine.oeis.BoundedPartitionPartTotals;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A210485 Number T(n,k) of parts in all partitions of n in which no part occurs more than k times; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A210485 extends LambdaTriangle {

  /** Construct the sequence. */
  public A210485() {
    this(new BoundedPartitionPartTotals());
  }

  private A210485(final BoundedPartitionPartTotals totals) {
    super(0, totals::atMost);
  }
}
