package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270758 Total sum of the sizes of all blocks with maximal element 4 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270758 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270758() {
    super(4, n -> n, n -> 4);
  }
}
