package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247119 Number of tilings of a 10 X n rectangle using 2n pentominoes of shape P.
 * @author Gregory Morse
 */
public class A247119 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247119() {
    super(10, "P", 0);
  }
}
