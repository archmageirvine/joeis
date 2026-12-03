package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270769 Total sum of the sizes of all blocks with minimal element 6 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270769 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270769() {
    super(6, n -> n, n -> n + 1 - 6);
  }
}
