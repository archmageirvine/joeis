package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270764 Total sum of the sizes of all blocks with maximal element 10 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270764 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270764() {
    super(10, n -> n, n -> 10);
  }
}
