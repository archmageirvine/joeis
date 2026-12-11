package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247120 Number of tilings of a 10 X n rectangle using 2n pentominoes of shape L.
 * @author Gregory Morse
 */
public class A247120 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247120() {
    super(10, "L", 0);
  }
}
