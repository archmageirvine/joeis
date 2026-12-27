package irvine.oeis.a387;

import irvine.oeis.PartialSumSequence;

/**
 * A387425 Partial sums of A387413.
 * @author Gregory Morse
 */
public class A387425 extends PartialSumSequence {

  /** Construct the sequence. */
  public A387425() {
    super(1, new A387413());
  }
}
