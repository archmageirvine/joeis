package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238782 Number of palindromic partitions of n whose least part has multiplicity 2.
 * @author Gregory Morse
 */
public class A238782 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238782() {
    super(1, false, 2, 2);
  }
}
