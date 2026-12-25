package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299234 Ranks of {2,3}-power towers that end with 3; see Comments.
 * @author Gregory Morse
 */
public class A299234 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299234() {
    super(Mode.END_THREE);
  }
}
