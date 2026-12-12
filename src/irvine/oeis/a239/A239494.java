package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239494 Number of (3,1)-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239494 extends LambdaSequence {

  /** Construct the sequence. */
  public A239494() {
    this(new SeparablePartitions());
  }

  private A239494(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 3, 1));
  }
}
