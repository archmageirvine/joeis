package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194981 Interspersion fractally induced by A194979, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194981 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194981() {
    super(new A194979(), Mode.ARRAY);
  }
}
