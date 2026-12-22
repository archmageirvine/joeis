package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238786 Number of palindromic partitions of n whose greatest part has multiplicity &lt;= 3.
 * @author Gregory Morse
 */
public class A238786 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238786() {
    super(1, true, 1, 3);
  }
}
