package irvine.oeis.a251;

import irvine.oeis.PentominoStripSequence;

/**
 * A251617 Number of tilings of a 5 X n rectangle using n pentominoes of shapes F, I, L, U.
 * @author Gregory Morse
 */
public class A251617 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A251617() {
    super(5, "FILU", 0);
  }
}
