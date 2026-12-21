package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238787 Number of palindromic partitions of n whose greatest part has multiplicity &lt;= 4.
 * @author Gregory Morse
 */
public class A238787 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238787() {
    super(1, true, 1, 4);
  }
}
