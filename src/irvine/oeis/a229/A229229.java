package irvine.oeis.a229;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.BlockSizePartitions;

/**
 * A229229 Number of set partitions of {1,...,n^2} into sets of size at most n.
 * @author Gregory Morse
 */
public class A229229 extends LambdaSequence {

  /** Construct the sequence. */
  public A229229() {
    super(0, n -> BlockSizePartitions.atMost(Math.toIntExact(Math.multiplyExact(n, n)), Math.toIntExact(n)));
  }
}
