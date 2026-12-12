package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247777 Number of tilings of a 5 X n rectangle using n pentominoes of any but the Z shape.
 * @author Gregory Morse
 */
public class A247777 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247777() {
    super(5, "-Z", 0);
  }
}
