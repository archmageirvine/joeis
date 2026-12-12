package irvine.oeis.a321;

import irvine.oeis.PentominoStripSequence;

/**
 * A321589 Number of tilings of a 6 X n rectangle using pentominoes of shapes X, Y, T and dominoes.
 * @author Gregory Morse
 */
public class A321589 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A321589() {
    super(6, "XYT", 2);
  }
}
