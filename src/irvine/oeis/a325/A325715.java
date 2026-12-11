package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325715 Number of separable partitions of n in which the number of distinct (repeatable) parts &lt;= 6.
 * @author Gregory Morse
 */
public class A325715 extends LambdaSequence {

  /** Construct the sequence. */
  public A325715() {
    this(new SeparablePartitions());
  }

  private A325715(final SeparablePartitions counter) {
    super(1, n -> counter.atMostDistinct(n, 6));
  }
}
