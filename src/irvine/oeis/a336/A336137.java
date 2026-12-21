package irvine.oeis.a336;

import irvine.math.partition.BlockSumDistribution;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A336137 Number of set partitions of the binary indices of n with equal block-sums.
 * @author Gregory Morse
 */
public class A336137 extends LambdaSequence {

  /** Construct the sequence. */
  public A336137() {
    super(0, n -> new BlockSumDistribution(BinaryIndexRows.indices(Z.valueOf(n))).equal());
  }
}
