package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.BlockSizePartitions;

/**
 * A227223 Number of set partitions of {1,...,2^n} into sets of size at most n.
 * @author Gregory Morse
 */
public class A227223 extends LambdaSequence {

  /** Construct the sequence. */
  public A227223() {
    super(0, n -> BlockSizePartitions.atMost(Z.ONE.shiftLeft(n).intValueExact(), Math.toIntExact(n)));
  }
}
