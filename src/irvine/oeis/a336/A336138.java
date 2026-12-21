package irvine.oeis.a336;

import irvine.math.partition.BlockSumDistribution;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A336138 Number of set partitions of the binary indices of n with distinct block-sums.
 * @author Gregory Morse
 */
public class A336138 extends LambdaSequence {

  /** Construct the sequence. */
  public A336138() {
    super(0, n -> new BlockSumDistribution(BinaryIndexRows.indices(Z.valueOf(n))).distinct());
  }
}
