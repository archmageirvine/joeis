package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194984 Interspersion fractally induced by A194964, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194984 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194984() {
    super(new A194964(), Mode.ARRAY);
  }
}
