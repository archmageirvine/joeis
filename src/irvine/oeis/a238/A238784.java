package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238784 Number of palindromic partitions of n whose least part has multiplicity 4.
 * @author Gregory Morse
 */
public class A238784 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238784() {
    super(1, false, 4, 4);
  }
}
