package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238790 Number of palindromic partitions of n whose least part has multiplicity &lt;= 4.
 * @author Gregory Morse
 */
public class A238790 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238790() {
    super(1, false, 1, 4);
  }
}
