package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238783 Number of palindromic partitions of n whose least part has multiplicity 3.
 * @author Gregory Morse
 */
public class A238783 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238783() {
    super(1, false, 3, 3);
  }
}
