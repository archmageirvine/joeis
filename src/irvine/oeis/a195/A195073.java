package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;

/**
 * A195073 Fractalization of (n-[n/sqrt(3)]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A195073 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195073() {
    super(new A195072(), Mode.FRACTAL);
  }
}
