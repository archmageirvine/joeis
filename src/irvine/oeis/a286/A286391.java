package irvine.oeis.a286;

import irvine.oeis.PentominoStripSequence;

/**
 * A286391 Number of tilings of a 6 X n rectangle using pentominoes of shapes X, Y, Z, T and monominoes.
 * @author Gregory Morse
 */
public class A286391 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A286391() {
    super(6, "XYZT", 1);
  }
}
