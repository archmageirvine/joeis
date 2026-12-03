package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270770 Total sum of the sizes of all blocks with minimal element 7 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270770 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270770() {
    super(7, n -> n, n -> n + 1 - 7);
  }
}
