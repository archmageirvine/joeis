package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299239 Ranks of palindromic {2,3}-power towers; see Comments.
 * @author Gregory Morse
 */
public class A299239 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299239() {
    super(Mode.PALINDROME);
  }
}
