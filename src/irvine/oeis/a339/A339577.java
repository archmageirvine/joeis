package irvine.oeis.a339;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.LambdaSequence;

/**
 * A339577 a(n) = product of nonzero entries in row n of A235791.
 * @author Gregory Morse
 */
public class A339577 extends LambdaSequence {

  /** Construct the sequence. */
  public A339577() {
    super(1, n -> ConsecutivePartitionRows.aggregate(n, ConsecutivePartitionRows.Statistic.PRODUCT));
  }
}
