package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194989 Inverse permutation of A194988; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194989 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194989() {
    super(new A194986(), Mode.INVERSE);
  }
}
