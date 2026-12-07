package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a019.A019446;

/**
 * A194968 Fractalization of (1+[n/r]), where [ ]=floor, r=(1+sqrt(5))/2 (the golden ratio), and n&gt;=1.
 * @author Gregory Morse
 */
public class A194968 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194968() {
    super(new A019446(), Mode.FRACTAL);
  }
}
