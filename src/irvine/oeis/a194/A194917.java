package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a189.A189663;

/**
 * A194917 Fractalization of (n-[nr-n]), where [ ]=floor and r=(1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A194917 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194917() {
    super(new A189663().skip(1), Mode.FRACTAL);
  }
}
