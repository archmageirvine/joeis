package irvine.oeis.a229;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.BlockSizePartitions;

/**
 * A229413 Number of set partitions of {1,...,3n} into sets of size at most n.
 * @author Gregory Morse
 */
public class A229413 extends LambdaSequence {

  /** Construct the sequence. */
  public A229413() {
    super(0, n -> BlockSizePartitions.atMost(Math.toIntExact(3 * n), Math.toIntExact(n)));
  }
}
