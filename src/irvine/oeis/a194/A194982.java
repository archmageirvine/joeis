package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194982 Inverse permutation to A194981; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194982 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194982() {
    super(new A194979(), Mode.INVERSE);
  }
}
