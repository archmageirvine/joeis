package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a189.A189663;

/**
 * A194919 Inverse permutation of A194918; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194919 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194919() {
    super(new A189663().skip(), Mode.INVERSE);
  }
}
