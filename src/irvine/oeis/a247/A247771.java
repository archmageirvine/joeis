package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247771 Number of tilings of a 5 X n rectangle using n pentominoes of any but the T shape.
 * @author Gregory Morse
 */
public class A247771 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247771() {
    super(5, "-T", 0);
  }
}
