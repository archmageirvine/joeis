package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238788 Number of palindromic partitions of n whose least part has multiplicity &lt;= 2.
 * @author Gregory Morse
 */
public class A238788 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238788() {
    super(1, false, 1, 2);
  }
}
