package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239495 Number of (4,1)-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239495 extends LambdaSequence {

  /** Construct the sequence. */
  public A239495() {
    this(new SeparablePartitions());
  }

  private A239495(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 4, 1));
  }
}
