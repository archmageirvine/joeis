package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238785 Number of palindromic partitions of n whose greatest part has multiplicity &lt;= 2.
 * @author Gregory Morse
 */
public class A238785 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238785() {
    super(1, true, 1, 2);
  }
}
