package irvine.oeis.a092;

import irvine.oeis.a000.A000290;
import irvine.oeis.partition.PartSizePartitionSubsequence;

/**
 * A092362 Number of partitions of n^2 into squares greater than 1.
 * @author Gregory Morse
 */
public class A092362 extends PartSizePartitionSubsequence {

  /** Construct the sequence. */
  public A092362() {
    super(0, new A000290(), new A000290().skip(2));
  }
}
