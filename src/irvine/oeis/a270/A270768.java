package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270768 Total sum of the sizes of all blocks with minimal element 5 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270768 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270768() {
    super(5, n -> n, n -> n + 1 - 5);
  }
}
