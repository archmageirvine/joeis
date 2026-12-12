package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325718 Number of separable partitions of n in which the number of distinct (repeatable) parts is &gt; 3.
 * @author Gregory Morse
 */
public class A325718 extends LambdaSequence {

  /** Construct the sequence. */
  public A325718() {
    this(new SeparablePartitions());
  }

  private A325718(final SeparablePartitions counter) {
    super(1, n -> counter.count(n).subtract(counter.atMostDistinct(n, 3)));
  }
}
