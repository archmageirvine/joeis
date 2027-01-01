package irvine.oeis.a288;

import irvine.oeis.PartialSumSequence;

/**
 * A288424 Partial sums of A288384.
 * @author Gregory Morse
 */
public class A288424 extends PartialSumSequence {

  /** Construct the sequence. */
  public A288424() {
    super(0, new A288384());
  }
}
