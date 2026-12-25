package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299229 {2,3}-power towers in increasing order, concatenated; see Comments.
 * @author Gregory Morse
 */
public class A299229 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299229() {
    super(Mode.DIGITS);
  }
}
