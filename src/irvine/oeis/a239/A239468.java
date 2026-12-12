package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239468 Number of 2-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239468 extends LambdaSequence {

  /** Construct the sequence. */
  public A239468() {
    this(new SeparablePartitions());
  }

  private A239468(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 2, -1));
  }
}
