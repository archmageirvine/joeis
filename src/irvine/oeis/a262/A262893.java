package irvine.oeis.a262;

import irvine.oeis.PartialSumSequence;

/**
 * A262893 Partial sums of A262890.
 * @author Gregory Morse
 */
public class A262893 extends PartialSumSequence {

  /** Construct the sequence. */
  public A262893() {
    super(0, new A262890());
  }
}
