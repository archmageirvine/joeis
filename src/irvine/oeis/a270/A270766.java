package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270766 Total sum of the sizes of all blocks with minimal element 3 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270766 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270766() {
    super(3, n -> n, n -> n + 1 - 3);
  }
}
