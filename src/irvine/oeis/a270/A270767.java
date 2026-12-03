package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270767 Total sum of the sizes of all blocks with minimal element 4 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270767 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270767() {
    super(4, n -> n, n -> n + 1 - 4);
  }
}
