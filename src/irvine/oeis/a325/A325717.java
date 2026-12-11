package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325717 Number of separable partitions of n in which the number of distinct (repeatable) parts is &gt; 2.
 * @author Gregory Morse
 */
public class A325717 extends LambdaSequence {

  /** Construct the sequence. */
  public A325717() {
    this(new SeparablePartitions());
  }

  private A325717(final SeparablePartitions counter) {
    super(1, n -> counter.count(n).subtract(counter.atMostDistinct(n, 2)));
  }
}
