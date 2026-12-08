package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a089.A089026;

/**
 * A195183 Fractalization of the prime marker sequence A089026.
 * @author Gregory Morse
 */
public class A195183 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195183() {
    super(new A089026(), Mode.FRACTAL);
  }
}
