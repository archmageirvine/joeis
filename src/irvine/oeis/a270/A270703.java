package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270703 Total sum of the sizes of all blocks with maximal element n in all set partitions of {1,2,...,2n-1}.
 * @author Gregory Morse
 */
public class A270703 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270703() {
    super(1, n -> 2 * n - 1, n -> n);
  }
}
