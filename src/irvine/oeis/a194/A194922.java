package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194922 Interspersion fractally induced by A194920, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194922 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194922() {
    super(new A194920(), Mode.ARRAY);
  }
}
