package irvine.oeis.a264;

import irvine.oeis.PentominoStripSequence;

/**
 * A264812 Number of tilings of a 5 X n rectangle using n pentominoes of shapes P, I, X.
 * @author Gregory Morse
 */
public class A264812 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A264812() {
    super(5, "PIX", 0);
  }
}
