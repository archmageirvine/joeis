package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194963 Inverse permutation of A194962; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194963 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194963() {
    super(new A194960(), Mode.INVERSE);
  }
}
