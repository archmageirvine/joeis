package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194961 Fractalization of A194960.
 * @author Gregory Morse
 */
public class A194961 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194961() {
    super(new A194960(), Mode.FRACTAL);
  }
}
