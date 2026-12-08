package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a053.A053824;

/**
 * A194965 Fractalization of (A053824(n+5)), n&gt;=0.
 * @author Gregory Morse
 */
public class A194965 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194965() {
    super(new A053824().skip(5), Mode.FRACTAL);
  }
}
