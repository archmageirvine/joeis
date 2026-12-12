package irvine.oeis.a278;

import irvine.oeis.PentominoStripSequence;

/**
 * A278876 Number of tilings of a 4 X n rectangle using pentominoes of any shape and monominoes.
 * @author Gregory Morse
 */
public class A278876 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A278876() {
    super(4, "FILNPTUVWXYZ", 1);
  }
}
