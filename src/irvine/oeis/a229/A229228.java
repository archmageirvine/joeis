package irvine.oeis.a229;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.BlockSizePartitions;

/**
 * A229228 Number of set partitions of {1,...,2n} into sets of size at most n.
 * @author Gregory Morse
 */
public class A229228 extends LambdaSequence {

  /** Construct the sequence. */
  public A229228() {
    super(0, n -> BlockSizePartitions.atMost(Math.toIntExact(2 * n), Math.toIntExact(n)));
  }
}
