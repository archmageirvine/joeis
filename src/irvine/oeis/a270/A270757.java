package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270757 Total sum of the sizes of all blocks with maximal element 3 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270757 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270757() {
    super(3, n -> n, n -> 3);
  }
}
