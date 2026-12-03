package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270761 Total sum of the sizes of all blocks with maximal element 7 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270761 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270761() {
    super(7, n -> n, n -> 7);
  }
}
