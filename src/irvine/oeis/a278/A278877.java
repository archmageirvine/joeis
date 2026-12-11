package irvine.oeis.a278;

import irvine.oeis.PentominoStripSequence;

/**
 * A278877 Number of tilings of a 6 X n rectangle using pentominoes of any shape and monominoes.
 * @author Gregory Morse
 */
public class A278877 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A278877() {
    super(6, "FILNPTUVWXYZ", 1);
  }
}
