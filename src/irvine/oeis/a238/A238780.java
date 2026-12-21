package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238780 Number of palindromic partitions of n whose greatest part has multiplicity 4.
 * @author Gregory Morse
 */
public class A238780 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238780() {
    super(0, true, 4, 4);
  }
}
