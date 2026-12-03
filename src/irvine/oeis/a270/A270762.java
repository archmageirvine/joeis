package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270762 Total sum of the sizes of all blocks with maximal element 8 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270762 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270762() {
    super(8, n -> n, n -> 8);
  }
}
