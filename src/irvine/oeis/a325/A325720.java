package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325720 Number of separable partitions of n in which the number of distinct (repeatable) parts is &gt; 5.
 * @author Gregory Morse
 */
public class A325720 extends LambdaSequence {

  /** Construct the sequence. */
  public A325720() {
    this(new SeparablePartitions());
  }

  private A325720(final SeparablePartitions counter) {
    super(1, n -> counter.count(n).subtract(counter.atMostDistinct(n, 5)));
  }
}
