package irvine.oeis.a296;

import irvine.oeis.DifferenceSequence;

/**
 * A296511 Number of toothpicks added at n-th stage to the toothpick structure of A296510.
 * @author Gregory Morse
 */
public class A296511 extends DifferenceSequence {

  /** Construct the sequence. */
  public A296511() {
    super(1, new A296510());
  }
}
