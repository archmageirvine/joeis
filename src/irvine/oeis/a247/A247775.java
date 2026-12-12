package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247775 Number of tilings of a 5 X n rectangle using n pentominoes of any but the X shape.
 * @author Gregory Morse
 */
public class A247775 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247775() {
    super(5, "-X", 0);
  }
}
