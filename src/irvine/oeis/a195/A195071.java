package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a194.A194920;

/**
 * A195071 Inverse permutation of A194922; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195071 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195071() {
    super(new A194920(), Mode.INVERSE);
  }
}
