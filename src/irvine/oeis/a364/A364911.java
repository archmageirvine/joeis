package irvine.oeis.a364;

import irvine.oeis.partition.LinearCombinationCounts;
import irvine.oeis.partition.LinearCombinationCounts.Parts;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A364911 Triangle read by rows where T(n,k) is the number of integer partitions with sum &lt;= n and with distinct parts summing to k.
 * @author Gregory Morse
 */
public class A364911 extends BoundedLambdaTable {

  private A364911(final LinearCombinationCounts counts) {
    super(0, 0, 1, 0, n -> n, (n, k) -> counts.cumulative(k, n - k));
  }

  /** Construct the sequence. */
  public A364911() {
    this(new LinearCombinationCounts(Parts.DISTINCT));
  }
}
