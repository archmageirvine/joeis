package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299241 Ranks of {2,3}-power towers in which #2's = #3's; see Comments.
 * @author Gregory Morse
 */
public class A299241 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299241() {
    super(Mode.BALANCED);
  }
}
