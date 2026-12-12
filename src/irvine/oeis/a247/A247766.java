package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247766 Number of tilings of a 5 X n rectangle using n pentominoes of any but the F shape.
 * @author Gregory Morse
 */
public class A247766 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247766() {
    super(5, "-F", 0);
  }
}
