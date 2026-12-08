package irvine.oeis.a339;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.LambdaSequence;

/**
 * A339576 Row sums of triangle A236104.
 * @author Gregory Morse
 */
public class A339576 extends LambdaSequence {

  /** Construct the sequence. */
  public A339576() {
    super(1, n -> ConsecutivePartitionRows.aggregate(n, ConsecutivePartitionRows.Statistic.SUM_SQUARES));
  }
}
