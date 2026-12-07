package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a002.A002260;

/**
 * A195112 Inverse permutation of A195111; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195112 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195112() {
    super(new A002260(), Mode.INVERSE);
  }
}
