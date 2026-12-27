package irvine.oeis.a298;

import irvine.oeis.base.PalindromicBlockPartitions;

/**
 * A298475 Minimal size of a palindromic partition of the binary representation of n.
 * @author Gregory Morse
 */
public class A298475 extends PalindromicBlockPartitions {

  /** Construct the sequence. */
  public A298475() {
    super(1, 2, Statistic.PARTS);
  }
}
