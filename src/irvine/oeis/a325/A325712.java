package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325712 Number of separable partitions of n in which the number of distinct (repeatable) parts &lt;= 3.
 * @author Gregory Morse
 */
public class A325712 extends LambdaSequence {

  /** Construct the sequence. */
  public A325712() {
    this(new SeparablePartitions());
  }

  private A325712(final SeparablePartitions counter) {
    super(1, n -> counter.atMostDistinct(n, 3));
  }
}
