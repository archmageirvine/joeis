package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270772 Total sum of the sizes of all blocks with minimal element 9 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270772 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270772() {
    super(9, n -> n, n -> n + 1 - 9);
  }
}
