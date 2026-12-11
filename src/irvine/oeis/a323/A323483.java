package irvine.oeis.a323;

import irvine.oeis.DisconnectedBarStripSequence;

/**
 * A323483 Number of tilings of a 16 X n rectangle using 2*n copies of the disconnected shape [oooo____oooo].
 * @author Gregory Morse
 */
public class A323483 extends DisconnectedBarStripSequence {

  /** Construct the sequence. */
  public A323483() {
    super(16, "oooo____oooo");
  }
}
