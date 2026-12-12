package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247776 Number of tilings of a 5 X n rectangle using n pentominoes of any but the Y shape.
 * @author Gregory Morse
 */
public class A247776 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247776() {
    super(5, "-Y", 0);
  }
}
