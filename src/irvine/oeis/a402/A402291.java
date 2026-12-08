package irvine.oeis.a402;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A402291 Terms in A377091 that begin a block of terms of the same sign.
 * @author Gregory Morse
 */
public class A402291 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A402291() {
    super(Measure.CROSS_START);
  }
}
