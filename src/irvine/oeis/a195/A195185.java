package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a089.A089026;

/**
 * A195185 Inverse permutation of A195184; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195185 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195185() {
    super(new A089026(), Mode.INVERSE);
  }
}
