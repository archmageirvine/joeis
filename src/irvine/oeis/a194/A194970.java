package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a019.A019446;

/**
 * A194970 Inverse permutation of A194969; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194970 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194970() {
    super(new A019446(), Mode.INVERSE);
  }
}
