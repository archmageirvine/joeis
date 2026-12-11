package irvine.oeis.a286;

import irvine.oeis.PentominoStripSequence;

/**
 * A286347 Number of tilings of a 6 X n rectangle using pentominoes of shapes X, Y, T and monominoes.
 * @author Gregory Morse
 */
public class A286347 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A286347() {
    super(6, "XYT", 1);
  }
}
