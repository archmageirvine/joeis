package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325711 Number of separable partitions of n in which the number of distinct (repeatable) parts &lt;= 2.
 * @author Gregory Morse
 */
public class A325711 extends LambdaSequence {

  /** Construct the sequence. */
  public A325711() {
    this(new SeparablePartitions());
  }

  private A325711(final SeparablePartitions counter) {
    super(1, n -> counter.atMostDistinct(n, 2));
  }
}
