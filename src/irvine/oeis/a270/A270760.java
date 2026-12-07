package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270760 Total sum of the sizes of all blocks with maximal element 6 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270760 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270760() {
    super(6, n -> n, n -> 6);
  }
}
