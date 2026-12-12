package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247769 Number of tilings of a 5 X n rectangle using n pentominoes of any but the N shape.
 * @author Gregory Morse
 */
public class A247769 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247769() {
    super(5, "-N", 0);
  }
}
