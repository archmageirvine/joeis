package irvine.oeis.a251;

import irvine.oeis.PentominoStripSequence;

/**
 * A251737 Number of tilings of a 5 X n rectangle using n pentominoes of shapes L, U, I.
 * @author Gregory Morse
 */
public class A251737 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A251737() {
    super(5, "LUI", 0);
  }
}
