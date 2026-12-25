package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299242 Ranks of {2,3}-power towers in which #2's &lt; #3's; see Comments.
 * @author Gregory Morse
 */
public class A299242 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299242() {
    super(Mode.MAJORITY_THREE);
  }
}
