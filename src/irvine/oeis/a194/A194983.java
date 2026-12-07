package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194983 Fractalization of (1+[n/sqrt(5)]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A194983 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194983() {
    super(new A194964(), Mode.FRACTAL);
  }
}
