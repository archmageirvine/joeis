package irvine.oeis.a246;

import irvine.oeis.PentominoStripSequence;

/**
 * A246764 Number of tilings of a 5 X n rectangle using n pentominoes of shapes P, I, N, T.
 * @author Gregory Morse
 */
public class A246764 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A246764() {
    super(5, "PINT", 0);
  }
}
