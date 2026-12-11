package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247774 Number of tilings of a 5 X n rectangle using n pentominoes of any but the W shape.
 * @author Gregory Morse
 */
public class A247774 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247774() {
    super(5, "-W", 0);
  }
}
