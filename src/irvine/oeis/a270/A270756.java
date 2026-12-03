package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270756 Total sum of the sizes of all blocks with maximal element 2 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270756 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270756() {
    super(2, n -> n, n -> 2);
  }
}
