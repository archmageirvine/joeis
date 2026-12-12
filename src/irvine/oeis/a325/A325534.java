package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325534 Number of separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A325534 extends LambdaSequence {

  /** Construct the sequence. */
  public A325534() {
    super(0, new SeparablePartitions()::count);
  }
}
