package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194921 Fractalization of (n - [n/sqrt(2)]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A194921 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194921() {
    super(new A194920(), Mode.FRACTAL);
  }
}
