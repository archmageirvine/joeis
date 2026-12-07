package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270763 Total sum of the sizes of all blocks with maximal element 9 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270763 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270763() {
    super(9, n -> n, n -> 9);
  }
}
