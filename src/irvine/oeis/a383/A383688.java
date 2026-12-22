package irvine.oeis.a383;

import irvine.oeis.PartialSumSequence;

/**
 * A383688 Partial sums of A383442.
 * @author Gregory Morse
 */
public class A383688 extends PartialSumSequence {

  /** Construct the sequence. */
  public A383688() {
    super(0, new A383442());
  }
}
