package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239470 Number of 4-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239470 extends LambdaSequence {

  /** Construct the sequence. */
  public A239470() {
    this(new SeparablePartitions());
  }

  private A239470(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 4, -1));
  }
}
