package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238779 Number of palindromic partitions of n with greatest part of multiplicity 2.
 * @author Gregory Morse
 */
public class A238779 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238779() {
    super(1, true, 2, 2);
  }
}
