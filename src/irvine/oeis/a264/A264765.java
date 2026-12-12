package irvine.oeis.a264;

import irvine.oeis.PentominoStripSequence;

/**
 * A264765 Number of tilings of a 5 X n rectangle using n pentominoes of shapes Z, I, P.
 * @author Gregory Morse
 */
public class A264765 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A264765() {
    super(5, "ZIP", 0);
  }
}
