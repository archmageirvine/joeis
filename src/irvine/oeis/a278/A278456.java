package irvine.oeis.a278;

import irvine.oeis.PentominoStripSequence;

/**
 * A278456 Number of tilings of a 5 X n rectangle using pentominoes of any shape and monominoes.
 * @author Gregory Morse
 */
public class A278456 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A278456() {
    super(5, "FILNPTUVWXYZ", 1);
  }
}
