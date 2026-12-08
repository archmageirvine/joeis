package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;

/**
 * A194916 Inverse permutation of A194915; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194916 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194916() {
    super(new A194990(), Mode.INVERSE);
  }
}
