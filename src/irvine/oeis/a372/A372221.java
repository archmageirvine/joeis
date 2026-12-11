package irvine.oeis.a372;

import irvine.oeis.PentominoStripSequence;

/**
 * A372221 Number of tilings of a 5 X n rectangle using n pentominoes of shapes T, W, I, X.
 * @author Gregory Morse
 */
public class A372221 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A372221() {
    super(5, "TWIX", 0);
  }
}
