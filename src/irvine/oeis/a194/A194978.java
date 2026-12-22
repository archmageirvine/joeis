package irvine.oeis.a194;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a049.A049474;

/**
 * A194978 Inverse permutation of A194977; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194978 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A194978() {
    super(new A049474().skip(), Mode.INVERSE);
  }
}
