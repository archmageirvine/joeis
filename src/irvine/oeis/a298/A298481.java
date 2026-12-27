package irvine.oeis.a298;

import irvine.oeis.base.PalindromicBlockPartitions;

/**
 * A298481 a(n) is the number of ways to partition the binary representation of n into the minimum number of palindromic parts.
 * @author Gregory Morse
 */
public class A298481 extends PalindromicBlockPartitions {

  /** Construct the sequence. */
  public A298481() {
    super(1, 2, Statistic.WAYS);
  }
}
