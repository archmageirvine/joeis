package irvine.oeis.a299;

import irvine.oeis.recur.BinaryPowerTowers;

/**
 * A299230 a(n) = height of n-th {2,3}-power tower; see Comments.
 * @author Gregory Morse
 */
public class A299230 extends BinaryPowerTowers {

  /** Construct the sequence. */
  public A299230() {
    super(Mode.HEIGHT);
  }
}
