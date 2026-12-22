package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;

/**
 * A195075 Inverse permutation of A195074; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195075 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195075() {
    super(new A195072(), Mode.INVERSE);
  }
}
