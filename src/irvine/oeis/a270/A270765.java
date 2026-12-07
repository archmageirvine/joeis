package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270765 Total sum of the sizes of all blocks with minimal element 2 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270765 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270765() {
    super(2, n -> n, n -> n + 1 - 2);
  }
}
