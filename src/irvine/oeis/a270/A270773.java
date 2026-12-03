package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270773 Total sum of the sizes of all blocks with minimal element 10 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270773 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270773() {
    super(10, n -> n, n -> n + 1 - 10);
  }
}
