package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247768 Number of tilings of a 5 X n rectangle using n pentominoes of any but the L shape.
 * @author Gregory Morse
 */
public class A247768 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247768() {
    super(5, "-L", 0);
  }
}
