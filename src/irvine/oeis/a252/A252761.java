package irvine.oeis.a252;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionPartWeights;

/**
 * A252761 Total sum of n-th powers of parts in all partitions of n.
 * @author Gregory Morse
 */
public class A252761 extends LambdaSequence {

  /** Construct the sequence. */
  public A252761() {
    super(0, n -> PartitionPartWeights.powerSum(n, n));
  }
}
