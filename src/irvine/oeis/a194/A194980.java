package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194980 Fractalization of (1+[n/sqrt(3)]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A194980 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194980() {
    super(new A194979(), Mode.FRACTAL);
  }
}
