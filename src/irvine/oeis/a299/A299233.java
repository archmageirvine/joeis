package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299233 Ranks of {2,3}-power towers that end with 2; see Comments.
 * @author Gregory Morse
 */
public class A299233 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299233() {
    super(Mode.END_TWO);
  }
}
