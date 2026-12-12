package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325649 Number of separable partitions of n in which the number of distinct (repeatable) parts is 5.
 * @author Gregory Morse
 */
public class A325649 extends LambdaSequence {

  /** Construct the sequence. */
  public A325649() {
    this(new SeparablePartitions());
  }

  private A325649(final SeparablePartitions counter) {
    super(1, n -> counter.distinct(n, 5));
  }
}
