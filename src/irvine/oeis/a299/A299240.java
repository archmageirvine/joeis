package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299240 Ranks of {2,3}-power towers in which #2's &gt; #3's; see Comments.
 * @author Gregory Morse
 */
public class A299240 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299240() {
    super(Mode.MAJORITY_TWO);
  }
}
