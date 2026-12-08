package irvine.oeis.a402;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A402290 Terms in A377091 that end a block of terms of the same sign.
 * @author Gregory Morse
 */
public class A402290 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A402290() {
    super(Measure.CROSS_END);
  }
}
