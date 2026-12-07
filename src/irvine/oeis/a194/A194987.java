package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194987 Fractalization of (1+[n/sqrt(6)]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A194987 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194987() {
    super(new A194986(), Mode.FRACTAL);
  }
}
