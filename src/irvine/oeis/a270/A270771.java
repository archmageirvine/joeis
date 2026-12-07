package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270771 Total sum of the sizes of all blocks with minimal element 8 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270771 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270771() {
    super(8, n -> n, n -> n + 1 - 8);
  }
}
