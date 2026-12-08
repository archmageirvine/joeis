package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a049.A049474;

/**
 * A194976 Fractalization of (1+[n/sqrt(2)]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A194976 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194976() {
    super(new A049474().skip(1), Mode.FRACTAL);
  }
}
