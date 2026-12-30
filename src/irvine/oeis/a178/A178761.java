package irvine.oeis.a178;

import irvine.oeis.PartialSumSequence;

/**
 * A178761 Cumulative number of tests performed to find the n-th term of the EKG sequence A064413.
 * @author Gregory Morse
 */
public class A178761 extends PartialSumSequence {

  /** Construct the sequence. */
  public A178761() {
    super(1, new A178760());
  }
}
