package irvine.oeis.a098;

import irvine.oeis.PartialSumSequence;

/**
 * A098382 Partial sums of A098381.
 * @author Gregory Morse
 */
public class A098382 extends PartialSumSequence {

  /** Construct the sequence. */
  public A098382() {
    super(1, new A098381());
  }
}
