package irvine.oeis.a247;

import irvine.oeis.PentominoStripSequence;

/**
 * A247773 Number of tilings of a 5 X n rectangle using n pentominoes of any but the V shape.
 * @author Gregory Morse
 */
public class A247773 extends PentominoStripSequence {

  /** Construct the sequence. */
  public A247773() {
    super(5, "-V", 0);
  }
}
