package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299235 Number of 2's in the n-th {2,3}-power tower; see Comments.
 * @author Gregory Morse
 */
public class A299235 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299235() {
    super(Mode.COUNT_TWO);
  }
}
