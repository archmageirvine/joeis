package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247196 Number of tilings of a 5 X n rectangle using n pentominoes of shapes T, I, P.
 * @author Gregory Morse
 */
public class A247196 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247196() {
    super(5, "TIP", 0);
  }
}
