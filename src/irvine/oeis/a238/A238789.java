package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238789 Number of palindromic partitions of n whose least part has multiplicity &lt;= 3.
 * @author Gregory Morse
 */
public class A238789 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238789() {
    super(1, false, 1, 3);
  }
}
