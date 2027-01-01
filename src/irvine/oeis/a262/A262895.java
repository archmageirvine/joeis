package irvine.oeis.a262;

import irvine.oeis.PartialSumSequence;

/**
 * A262895 Partial sums of A262894.
 * @author Gregory Morse
 */
public class A262895 extends PartialSumSequence {

  /** Construct the sequence. */
  public A262895() {
    super(0, new A262894());
  }
}
