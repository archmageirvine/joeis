package irvine.oeis.a322;

import irvine.oeis.DisconnectedBarStripSequence;

/**
 * A322473 Number of tilings of a 20 X n rectangle using 2*n copies of the disconnected shape [ooooo_____ooooo].
 * @author Gregory Morse
 */
public class A322473 extends DisconnectedBarStripSequence {

  /** Construct the sequence. */
  public A322473() {
    super(20, "ooooo_____ooooo");
  }
}
