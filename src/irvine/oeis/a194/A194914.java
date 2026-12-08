package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194914 Fractalization of (1+[n/sqrt(8)]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A194914 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194914() {
    super(new A194990(), Mode.FRACTAL);
  }
}
