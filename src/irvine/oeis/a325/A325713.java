package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325713 Number of separable partitions of n in which the number of distinct (repeatable) parts &lt;= 4.
 * @author Gregory Morse
 */
public class A325713 extends LambdaSequence {

  /** Construct the sequence. */
  public A325713() {
    this(new SeparablePartitions());
  }

  private A325713(final SeparablePartitions counter) {
    super(1, n -> counter.atMostDistinct(n, 4));
  }
}
