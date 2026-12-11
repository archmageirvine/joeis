package irvine.oeis.a273;

import irvine.oeis.PentominoStripSequence;

/**
 * A273477 Number of tilings of a 7 X n rectangle using pentominoes of shapes W, U, X and monominoes.
 * @author Gregory Morse
 */
public class A273477 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A273477() {
    super(7, "WUX", 1);
  }
}
