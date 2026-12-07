package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a008.A008621;

/**
 * A195079 Fractalization of (1+[n/4]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A195079 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195079() {
    super(new A008621().skip(1), Mode.FRACTAL);
  }
}
