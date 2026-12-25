package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299236 Number of 3's in the n-th {2,3}-power tower; see Comments.
 * @author Gregory Morse
 */
public class A299236 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299236() {
    super(Mode.COUNT_THREE);
  }
}
