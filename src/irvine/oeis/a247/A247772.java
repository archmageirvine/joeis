package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247772 Number of tilings of a 5 X n rectangle using n pentominoes of any but the U shape.
 * @author Gregory Morse
 */
public class A247772 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247772() {
    super(5, "-U", 0);
  }
}
