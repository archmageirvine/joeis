package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194985 Inverse permutation of A194984; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194985 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194985() {
    super(new A194964(), Mode.INVERSE);
  }
}
