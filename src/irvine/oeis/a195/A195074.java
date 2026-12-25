package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;

/**
 * A195074 Interspersion fractally induced by A195072, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A195074 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195074() {
    super(new A195072(), Mode.ARRAY);
  }
}
