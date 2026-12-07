package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a004.A004736;

/**
 * A195109 Inverse permutation of A195108; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195109 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195109() {
    super(new A004736(), Mode.INVERSE);
  }
}
