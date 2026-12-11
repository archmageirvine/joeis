package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325716 Number of separable partitions of n in which the number of distinct (repeatable) parts is &gt; 1.
 * @author Gregory Morse
 */
public class A325716 extends LambdaSequence {

  /** Construct the sequence. */
  public A325716() {
    this(new SeparablePartitions());
  }

  private A325716(final SeparablePartitions counter) {
    super(1, n -> counter.count(n).subtract(counter.atMostDistinct(n, 1)));
  }
}
