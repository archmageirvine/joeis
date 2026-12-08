package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194962 Interspersion fractally induced by A194960.
 * @author Gregory Morse
 */
public class A194962 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194962() {
    super(new A194960(), Mode.ARRAY);
  }
}
