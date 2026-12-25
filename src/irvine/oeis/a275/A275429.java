package irvine.oeis.a275;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.BlockSizePartitions;

/**
 * A275429 Number of set partitions of [n] such that n is a multiple of each block size.
 * @author Gregory Morse
 */
public class A275429 extends LambdaSequence {

  /** Construct the sequence. */
  public A275429() {
    super(0, n -> new BlockSizePartitions(1, Math.toIntExact(n), k -> n % k == 0, false).count(Math.toIntExact(n)));
  }
}
