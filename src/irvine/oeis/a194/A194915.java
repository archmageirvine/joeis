package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194915 Interspersion fractally induced by A194990, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194915 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194915() {
    super(new A194990(), Mode.ARRAY);
  }
}
