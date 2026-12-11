package irvine.oeis.a278;

import irvine.oeis.PentominoStripSequence;

/**
 * A278964 Number of tilings of a 6 X n rectangle using pentominoes of shapes L, U, X and monominoes.
 * @author Gregory Morse
 */
public class A278964 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A278964() {
    super(6, "LUX", 1);
  }
}
