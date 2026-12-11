package irvine.oeis.a320;

import irvine.oeis.DisconnectedBarStripSequence;

/**
 * A320437 Number of tilings of a 12 X n rectangle using 3*n copies of the disconnected shape [o_oo_o].
 * @author Gregory Morse
 */
public class A320437 extends DisconnectedBarStripSequence {

  /** Construct the sequence. */
  public A320437() {
    super(12, "o_oo_o");
  }
}
