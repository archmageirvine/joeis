package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247828 Number of tilings of a 5 X n rectangle using n pentominoes of any shape including exactly one X shape.
 * @author Gregory Morse
 */
public class A247828 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247828() {
    super(5, "FILNPTUVWYZ", 0, 'X');
  }
}
