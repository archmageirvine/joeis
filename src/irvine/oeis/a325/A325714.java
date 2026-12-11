package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325714 Number of separable partitions of n in which the number of distinct (repeatable) parts &lt;= 5.
 * @author Gregory Morse
 */
public class A325714 extends LambdaSequence {

  /** Construct the sequence. */
  public A325714() {
    this(new SeparablePartitions());
  }

  private A325714(final SeparablePartitions counter) {
    super(1, n -> counter.atMostDistinct(n, 5));
  }
}
