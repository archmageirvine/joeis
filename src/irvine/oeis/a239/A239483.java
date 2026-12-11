package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239483 Number of (3,0)-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239483 extends LambdaSequence {

  /** Construct the sequence. */
  public A239483() {
    this(new SeparablePartitions());
  }

  private A239483(final SeparablePartitions counter) {
    super(4, n -> counter.alternating(n, 3, 0));
  }
}
