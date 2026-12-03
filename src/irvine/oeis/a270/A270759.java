package irvine.oeis.a270;

import irvine.oeis.SetPartitionBlockSizeSequence;

/**
 * A270759 Total sum of the sizes of all blocks with maximal element 5 in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270759 extends SetPartitionBlockSizeSequence {

  /** Construct the sequence. */
  public A270759() {
    super(5, n -> n, n -> 5);
  }
}
