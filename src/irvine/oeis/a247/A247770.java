package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247770 Number of tilings of a 5 X n rectangle using n pentominoes of any but the P shape.
 * @author Gregory Morse
 */
public class A247770 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247770() {
    super(5, "-P", 0);
  }
}
