package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a004.A004736;

/**
 * A195107 Fractalization of the fractal sequence A004736.
 * @author Gregory Morse
 */
public class A195107 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195107() {
    super(new A004736(), Mode.FRACTAL);
  }
}
